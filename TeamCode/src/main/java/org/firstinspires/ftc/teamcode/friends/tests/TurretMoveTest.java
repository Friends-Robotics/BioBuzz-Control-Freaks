package org.firstinspires.ftc.teamcode.friends.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.friends.subsystems.TurretSubsystem;

@TeleOp
public class TurretMoveTest extends OpMode {

    TurretSubsystem turret;

    @Override
    public void init() {
        turret = new TurretSubsystem(hardwareMap);
        telemetry.addLine("WARNING -- Make sure the the turret is facing directly forward");
    }

    @Override
    public void loop() {
        turret.ManualTurret(gamepad1.right_stick_x);
        Telemetry();
    }

    public void Telemetry() {
        telemetry.addData("Encoder Pos", turret.GetPos());
        telemetry.addData("Power", turret.GetPower());
    }
}