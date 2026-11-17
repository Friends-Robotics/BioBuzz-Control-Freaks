package org.firstinspires.ftc.teamcode.friends.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.friends.subsystems.TurretSubsystem;

public class TurretMoveTest extends OpMode {

    TurretSubsystem turret;
    public void init() {turret = new TurretSubsystem(hardwareMap);}

    public void loop() {
        turret.ManualTurret(gamepad1.right_stick_x);
    }

}
