
package org.firstinspires.ftc.teamcode.friends.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

import commands.base.Subsystem;

import org.firstinspires.ftc.teamcode.friends.controllers.ShooterController;

public class ShooterSubsystem implements Subsystem {

    private final DcMotorEx rightShooterMotor;
    private final DcMotorEx leftShooterMotor;
    private final DcMotorEx transferMotor;

    private final ShooterController leftController;
    private final ShooterController rightController;

    private Servo feederServo;
    private Servo angleServo;

    public static final double TRANSFER_POWER = 0.75;

    public ShooterSubsystem(HardwareMap hardwareMap) {

        transferMotor = hardwareMap.get(DcMotorEx.class, "TM");
        transferMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        transferMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        transferMotor.setZeroPowerBehavior(
                DcMotor.ZeroPowerBehavior.BRAKE
        );

        leftShooterMotor = hardwareMap.get(DcMotorEx.class, "SRM");
        leftShooterMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        leftShooterMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftShooterMotor.setZeroPowerBehavior(
                DcMotor.ZeroPowerBehavior.FLOAT
        );

        rightShooterMotor = hardwareMap.get(DcMotorEx.class, "SLM");
        rightShooterMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        rightShooterMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightShooterMotor.setZeroPowerBehavior(
                DcMotor.ZeroPowerBehavior.FLOAT
        );

        leftController = new ShooterController();
        rightController = new ShooterController();
    }

    public void shoot(double targetVelocity) {

        double leftPower = leftController.update(
                targetVelocity,
                leftShooterMotor.getVelocity()
        );

        double rightPower = rightController.update(
                targetVelocity,
                rightShooterMotor.getVelocity()
        );

        leftShooterMotor.setPower(leftPower);
        rightShooterMotor.setPower(rightPower);
    }

    public boolean isReady() {
        return leftController.isReady()
                && rightController.isReady();
    }

    public double getLeftVelocity() {
        return leftShooterMotor.getVelocity();
    }

    public double getRightVelocity() {
        return rightShooterMotor.getVelocity();
    }

    public double getLeftPower() {
        return leftController.getPower();
    }

    public double getRightPower() {
        return rightController.getPower();
    }

    // Transfer control

    public void transfer() {
        transferMotor.setPower(TRANSFER_POWER);
    }

    public void reverse() {
        transferMotor.setPower(-TRANSFER_POWER);
    }

    public void stop() {
        transferMotor.setPower(0);
    }

    public void stopShooter() {
        shoot(0);
    }

    public void resetControllers() {
        leftController.reset();
        rightController.reset();

        leftShooterMotor.setPower(0);
        rightShooterMotor.setPower(0);
    }
}
