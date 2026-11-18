
package org.firstinspires.ftc.teamcode.friends.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.friends.subsystems.TurretSubsystem;

@TeleOp
public class TurretMoveTest extends OpMode {

    private TurretSubsystem turret;

    @Override
    public void init() {
        turret = new TurretSubsystem(hardwareMap);

        telemetry.addLine("WARNING: Make sure turret is facing directly forward");
        telemetry.update();
    }

    @Override
    public void loop() {
        turret.ManualTurret(gamepad1.right_stick_x);
        Telemetry();
    }

    public void Telemetry() {
        telemetry.addData("Encoder Pos", turret.GetPos());
        telemetry.addData("Power", turret.GetPower());

        telemetry.update();
    }

    @Override
    public void stop() {
        turret.SetPower(0);
    }
}
