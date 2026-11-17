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
    //Calculate targetencoderPos based on odometry

    public double Update(double targetEncoderPos , double currentEncoderPos){
        output = pidf.calculate(targetEncoderPos, currentEncoderPos);
        return output;
    }

    /*public boolean FindGoalForTrack(Pose robotPose, Pose SouthGoal, Pose NorthGoal)
    {
        return
    }

    public double CalulateAngle(Pose robotPose, boolean IsSouth)
    {
        //Change goal tracking based on closest goal
    }*/

}
