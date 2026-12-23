package org.firstinspires.ftc.teamcode.friends._opmodes.teleop;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.robot.Robot;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.friends.controllers.*;
import org.firstinspires.ftc.teamcode.friends.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.friends.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.friends.subsystems.ShooterSubsystem;

@TeleOp(name = "Competition")
public class Competition extends LinearOpMode {
    enum RobotState { IDLE, INTAKING, OUTTAKING}
    enum AllianceColour {BLUE, RED}
    private RobotState currentState = RobotState.IDLE;

    // Subsystems
    private DriveSubsystem driveSubsystem;
    private IntakeSubsystem intakeSubsystem;
    private ShooterSubsystem shooterSubsystem;

    AllianceColour allianceColour;

    @Override
    public void runOpMode() throws InterruptedException {
        // Initialise subsystems -> subsystems wrap discrete sections of the robot hardware and
        // provide an easily consumable interface. They should be responsible for tracking local
        // state but not global state, which is tracked by this class.
        driveSubsystem = new DriveSubsystem(hardwareMap);
        intakeSubsystem = new IntakeSubsystem(hardwareMap);
        shooterSubsystem = new ShooterSubsystem(hardwareMap);

        AllianceColour allianceColour = selectAlliance();

        waitForStart();

        while (opModeIsActive()) {
            // Handle driving with the driving subsystem
            driveSubsystem.drive(gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    -gamepad1.right_stick_x);

            // Handle global state -> global state refers to how subsystems interact. This is when
            // subsystems would interfere with one another, e.g. you cannot intake and shoot at the
            // same time. This is handled in this class to reduce code coupling. Ideally, subsystems
            // should NEVER interact with one another directly, e.g. the shooter needs to have a
            // reference to the intake to know what it's doing. Driving is not considered state as
            // there is never a time when driving control should be disabled.
            handleState();

            // Temporarily test the transfer
            if (gamepad1.right_bumper) {
                shooterSubsystem.transfer();
            }
        }
    }

    private AllianceColour selectAlliance() {
        AllianceColour allianceColour = AllianceColour.BLUE;

        while (!opModeIsActive() && !isStopRequested()) {
            telemetry.addLine("Which net are you shooting into");
            telemetry.addLine("Red: (Dpad Up) Blue: (Dpad Down)");

            if (gamepad1.dpad_up || gamepad2.dpad_up) {
                allianceColour = AllianceColour.RED;
            } else if (gamepad1.dpad_down || gamepad2.dpad_down) {
                allianceColour = AllianceColour.BLUE;
            }

            telemetry.addData("Selected", allianceColour == AllianceColour.BLUE ? "Blue" : "Red");
            telemetry.update();
            sleep(50);
        }

        return allianceColour;
    }

    private void handleState() {
        // These are the control ordered by priority:
        // 1) INTAKING
        // 2) OUTTAKING
        if (gamepad1.right_trigger > 0.1) {
            currentState = RobotState.INTAKING;
        } else if (gamepad1.left_trigger > 0.1) {
            currentState = RobotState.OUTTAKING;
        } else {
            currentState = RobotState.IDLE;
        }

        // Decide what to do based on the state
        switch (currentState) {
            case IDLE:
                intakeSubsystem.stop();
                break;

            case INTAKING:
                intakeSubsystem.intake();
                break;

            case OUTTAKING:
                intakeSubsystem.outtake();
                break;
        }

        // If the intake is jammed, this could mean it is full so rumble to warn the driver
        if (intakeSubsystem.isJammed()) {
            gamepad1.rumble(100);
        }
    }
}
