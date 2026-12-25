package org.firstinspires.ftc.teamcode.friends.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import commands.base.Subsystem;

public class ShooterSubsystem implements Subsystem {

    private DcMotorEx rightShooterMotor;
    private DcMotorEx leftShooterMotor;
    private DcMotorEx transferMotor;
    private Servo feederServo;
    private Servo angleServo;

    public static final double TRANSFER_POWER = 0.75;

    public ShooterSubsystem(com.qualcomm.robotcore.hardware.HardwareMap hardwareMap) {
        transferMotor = hardwareMap.get(DcMotorEx.class, "TM");
        transferMotor.setDirection(DcMotorSimple.Direction.FORWARD);

        leftShooterMotor = hardwareMap.get(DcMotorEx.class, "SRM");
        transferMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        transferMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        rightShooterMotor = hardwareMap.get(DcMotorEx.class, "SLM");
        transferMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        transferMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void transfer() {
        transferMotor.setPower(TRANSFER_POWER);
    }
    public void reverse() { transferMotor.setPower(-TRANSFER_POWER); }
    public void stop() { transferMotor.setPower(0); }

    public void shoot(double power) {
        leftShooterMotor.setPower(power);
        rightShooterMotor.setPower(power);
    }

    public double getLeftVelocity() {
        return leftShooterMotor.getVelocity();
    }

    public double getRightVelocity() {
        return rightShooterMotor.getVelocity();
    }
}
