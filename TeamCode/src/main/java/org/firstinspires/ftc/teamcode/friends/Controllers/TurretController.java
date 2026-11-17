package org.firstinspires.ftc.teamcode.friends.Controllers;

import com.pedropathing.math.Pose;

import Utils.Constants;

public class TurretController {

    PIDF pidf;

    public double output;
    public TurretController()
    {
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
                0,
                Constants.Turret.MAX_POWER
        );
    }

    public double Update(double currentEncoderPos, Pose robotPose , Pose SouthGoal, Pose NorthGoal){
        output = pidf.calculate(GetTargetEncoderPos(robotPose, SouthGoal, NorthGoal), currentEncoderPos);
        return output;
    }

    public boolean IsSouthClose(Pose robotPose, Pose SouthGoal, Pose NorthGoal)
    {
        double distFromNorth = NorthGoal.distance(robotPose);
        double distFromSouth = SouthGoal.distance(robotPose);

        return distFromNorth > distFromSouth;
    }

    public double CalcAngle(Pose robotPose, Pose SouthGoal, Pose NorthGoal) {
        if (IsSouthClose(robotPose, SouthGoal, NorthGoal)) {
            double diffY = Math.abs(SouthGoal.y() - robotPose.y());
            double diffX = Math.abs(SouthGoal.x() - robotPose.x());

            return Math.atan2(diffY, diffX);
        } else {
            double diffY = Math.abs(NorthGoal.y() - robotPose.y());
            double diffX = Math.abs(NorthGoal.x() - robotPose.x());

            return Math.atan2(diffY, diffX);
        }
    }

    public double GetTargetEncoderPos(Pose robotPose, Pose SouthGoal, Pose NorthGoal)
    {
        double angle = CalcAngle(robotPose, SouthGoal, NorthGoal);
        return Constants.Turret.TICKS_PER_CIRCLE / (360 / angle);
    }


}
