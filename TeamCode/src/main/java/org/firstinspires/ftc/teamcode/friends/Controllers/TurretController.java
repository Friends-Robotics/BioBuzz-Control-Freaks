package org.firstinspires.ftc.teamcode.friends.Controllers;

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

    public double Update(double targetEncoderPos , double currentEncoderPos){
        output = pidf.calculate(targetEncoderPos, currentEncoderPos);
        return output;
    }



}
