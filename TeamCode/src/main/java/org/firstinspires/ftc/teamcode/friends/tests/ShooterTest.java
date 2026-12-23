package org.firstinspires.ftc.teamcode.friends.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.friends.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.friends.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.friends.subsystems.ShooterSubsystem;

@TeleOp(name = "Shooter Test", group = "Test")
public class ShooterTest extends LinearOpMode {
    private ShooterSubsystem shooterSubsystem;
    private IntakeSubsystem intakeSubsystem;
    private double power;

    @Override
    public void runOpMode() {
        shooterSubsystem = new ShooterSubsystem(hardwareMap);
        intakeSubsystem = new IntakeSubsystem(hardwareMap);

        Gamepad currentGamepad1 = new Gamepad();
        Gamepad previousGamepad1 = new Gamepad();

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {
            previousGamepad1.copy(currentGamepad1);
            currentGamepad1.copy(gamepad1);

            // Handle the shooter
            if(gamepad1.touchpad) {
                shooterSubsystem.shoot(power);
            } else {
                shooterSubsystem.shoot(0);
            }

            if (currentGamepad1.dpad_up && !previousGamepad1.dpad_up) {
                power += 0.1f;
            }
            if (currentGamepad1.dpad_down && !previousGamepad1.dpad_down){
                power -= 0.1f;
            }

            power = Math.min(1.0f, power);
            power = Math.max(-1.0f, power);

            // Handle the intake
            if (gamepad1.right_trigger > 0.1) {
                intakeSubsystem.intake();
                shooterSubsystem.transfer();
            } else if (gamepad1.left_trigger > 0.1) {
                intakeSubsystem.outtake();
                shooterSubsystem.reverse();
            } else {
                intakeSubsystem.stop();
                shooterSubsystem.stop();
            }

            telemetry.addData("Power: ", power);
            telemetry.addData("Left Velocity: ", shooterSubsystem.getLeftVelocity());
            telemetry.addData("Right Velocity: ", shooterSubsystem.getRightVelocity());
            telemetry.update();
        }
    }
}
