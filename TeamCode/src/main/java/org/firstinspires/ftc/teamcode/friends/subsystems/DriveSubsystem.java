package org.firstinspires.ftc.teamcode.friends.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import commands.base.Subsystem;

public class DriveSubsystem implements Subsystem{

    private final DcMotorEx backRightMotor;
    private final DcMotorEx backLeftMotor;
    private final DcMotorEx frontRightMotor;
    private final DcMotorEx frontLeftMotor;

    public static final double DEADBAND = 0.05;
    public static final double SPEED_MULTIPLIER = 0.8;
    public static final double STRAFE_SPEED_MULTIPLIER = 0.9;
    public static final double MAX_ACCEL = 0.3;

    private double lastFL = 0;
    private double lastBL = 0;
    private double lastFR = 0;
    private double lastBR = 0;

    public DriveSubsystem(com.qualcomm.robotcore.hardware.HardwareMap hardwareMap) {
        frontRightMotor = hardwareMap.get(DcMotorEx.class, "FRM");
        frontRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLeftMotor = hardwareMap.get(DcMotorEx.class, "FLM");
        frontLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontLeftMotor.setDirection(DcMotorSimple.Direction.FORWARD);

        backRightMotor = hardwareMap.get(DcMotorEx.class, "BRM");
        backRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        backLeftMotor = hardwareMap.get(DcMotorEx.class, "BLM");
        backLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void drive(double drive, double strafe, double rotate)
    {
        drive = Math.abs(drive) < DEADBAND ? 0 : drive;
        strafe = Math.abs(strafe) < DEADBAND ? 0 : strafe;
        rotate = Math.abs(rotate) < DEADBAND ? 0 : rotate;

        double targetFL = drive + (strafe * STRAFE_SPEED_MULTIPLIER) + rotate;
        double targetBL = drive - (strafe * STRAFE_SPEED_MULTIPLIER) + rotate;
        double targetFR = drive - (strafe * STRAFE_SPEED_MULTIPLIER) - rotate;
        double targetBR = drive + (strafe * STRAFE_SPEED_MULTIPLIER) - rotate;

        double max = Math.max(Math.abs(targetFL),
                Math.max(Math.abs(targetBL),
                        Math.max(Math.abs(targetFR),
                                Math.abs(targetBR))));

        if (max > 1.0) {
            targetFL /= max; targetBL /= max; targetFR /= max; targetBR /= max;
        }

        lastFL = ramp(lastFL, targetFL * SPEED_MULTIPLIER);
        lastBL = ramp(lastBL, targetBL * SPEED_MULTIPLIER);
        lastFR = ramp(lastFR, targetFR * SPEED_MULTIPLIER);
        lastBR = ramp(lastBR, targetBR * SPEED_MULTIPLIER);

        frontLeftMotor.setPower(lastFL);
        backLeftMotor.setPower(lastBL);
        frontRightMotor.setPower(lastFR);
        backRightMotor.setPower(lastBR);
    }

    private double ramp(double current, double target) {
        double delta = target - current;
        if (Math.abs(delta) > MAX_ACCEL) {
            return current + (Math.signum(delta) * MAX_ACCEL);
        } else {
            return target;
        }
    }
}
