
package org.firstinspires.ftc.teamcode.friends.controllers;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.friends.Constants;
import Utils.LowPassFilter;

public class ShooterController {

    private final PIDF pidf;
    private final LowPassFilter velocityFilter;
    private final ElapsedTime readyTimer = new ElapsedTime();

    private double targetVelocity;
    private double currentVelocity;
    private double output;

    private boolean readyTiming = false;
    private boolean ready = false;

    public ShooterController() {

        pidf = new PIDF(
                Constants.Shooter.kP,
                Constants.Shooter.kI,
                Constants.Shooter.kD,
                Constants.Shooter.kS,
                Constants.Shooter.kV,
                0,
                0,
                Constants.Shooter.iLimit
        );

        pidf.setOutputBounds(
                0,
                Constants.Shooter.MAX_POWER
        );

        velocityFilter = new LowPassFilter(
                Constants.Shooter.RPM_LPF_GAIN
        );
    }

    public double update(double target, double measured) {

        targetVelocity = target;
        currentVelocity = velocityFilter.estimate(measured);

        if (target <= 0) {
            pidf.reset();
            output = 0;

            readyTiming = false;
            ready = false;

            return output;
        }

        output = pidf.calculate(
                targetVelocity,
                currentVelocity,
                targetVelocity,
                0
        );

        if (isAtTargetVelocity()) {

            if (!readyTiming) {
                readyTimer.reset();
                readyTiming = true;
            }

            ready = readyTimer.seconds() >= 0.5;

        } else {
            readyTiming = false;
            ready = false;
        }

        return output;
    }

    public boolean isAtTargetVelocity() {
        return Math.abs(currentVelocity - targetVelocity)
                <= Constants.Shooter.RPM_TOLERANCE;
    }

    public boolean isReady() {
        return ready;
    }

    public double getVelocity() {
        return currentVelocity;
    }

    public double getTargetVelocity() {
        return targetVelocity;
    }

    public double getPower() {
        return output;
    }

    public void reset() {

        pidf.reset();
        velocityFilter.reset();

        readyTimer.reset();

        targetVelocity = 0;
        currentVelocity = 0;
        output = 0;

        readyTiming = false;
        ready = false;
    }
}
