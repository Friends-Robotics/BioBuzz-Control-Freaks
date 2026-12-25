
package org.firstinspires.ftc.teamcode.friends.controllers;

import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.friends.Constants;

public class TurretController {

    private final PIDF pidf;

    public double output;

    public TurretController() {

        pidf = new PIDF(
                Constants.Turret.kP,
                Constants.Turret.kI,
                Constants.Turret.kD,
                Constants.Turret.kS,
                Constants.Turret.kV,
                Constants.Turret.kA,
                Constants.Turret.kG,
                Constants.Turret.iLimit
        );

        pidf.setOutputBounds(
                -Constants.Turret.MAX_POWER,
                Constants.Turret.MAX_POWER
        );
    }




    // Main controller update
    public double Update(
            double encoderTicks,
            Pose robotPose,
            Pose SouthGoal,
            Pose NorthGoal
    ) {

        double targetAngle = GetTargetAngle(
                robotPose,
                SouthGoal,
                NorthGoal
        );

        double currentAngle = GetTurretAngle(encoderTicks);

        double error = AngleDifference(
                targetAngle,
                currentAngle
        );

        output = Calculate(currentAngle ,error);

        return output;
    }

    public double Calculate(double target, double error) {
        return pidf.calculate(target, error);
    }

    public void Reset() {
        pidf.reset();
    }

    public void SetGains()
    {
        pidf.setGains(
                Constants.Turret.kP,
                Constants.Turret.kI,
                Constants.Turret.kD,
                Constants.Turret.kS,
                Constants.Turret.kV,
                Constants.Turret.kA,
                Constants.Turret.kG
        );
    }


    public double GetTurretAngle(double encoderTicks) {
        double angle = encoderTicks * (2 * Math.PI /
                Constants.Turret.TICKS_PER_CIRCLE);

        return NormaliseAngle(angle);
    }

    public boolean IsSouthClose(
            Pose robotPose,
            Pose SouthGoal,
            Pose NorthGoal
    ) {

        double distFromNorth = NorthGoal.distance(robotPose);
        double distFromSouth = SouthGoal.distance(robotPose);

        return distFromSouth < distFromNorth;
    }

    public double CalcAngle(
            Pose robotPose,
            Pose SouthGoal,
            Pose NorthGoal
    ) {

        Pose target = IsSouthClose(
                robotPose,
                SouthGoal,
                NorthGoal
        ) ? SouthGoal : NorthGoal;

        double diffY = target.y() - robotPose.y();
        double diffX = target.x() - robotPose.x();

        return Math.atan2(diffY, diffX);
    }

    public double GetTargetAngle(
            Pose robotPose,
            Pose SouthGoal,
            Pose NorthGoal
    ) {

        double fieldAngle = CalcAngle(
                robotPose,
                SouthGoal,
                NorthGoal
        );

        double turretAngle = fieldAngle - robotPose.heading();

        return NormaliseAngle(turretAngle);
    }

    public double AngleDifference(
            double target,
            double current
    ) {

        return Math.atan2(
                Math.sin(target - current),
                Math.cos(target - current)
        );
    }

    public double NormaliseAngle(double angle) {

        return Math.atan2(
                Math.sin(angle),
                Math.cos(angle)
        );
    }
}
