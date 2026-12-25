package org.firstinspires.ftc.teamcode.friends.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.friends.Constants;
import org.firstinspires.ftc.teamcode.friends.controllers.TurretController;
import org.firstinspires.ftc.teamcode.friends.subsystems.TurretSubsystem;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;

@TeleOp
public class TurretAlignTest extends OpMode {

    double targetAngle = Math.toRadians(90);
    TurretSubsystem turret;
    TurretController controller;

    boolean lastA = false;
    boolean lastY = false;
    double error;
    double output;
    @Override
    public void init()
    {
        turret = new TurretSubsystem(hardwareMap);
        controller = new TurretController();

        FtcDashboard dashboard = FtcDashboard.getInstance();

        telemetry = new MultipleTelemetry(
                telemetry,
                dashboard.getTelemetry()
        );
    }

    @Override
    public void loop()
    {
        controller.SetGains();

        if (gamepad1.a && !lastA) {
            targetAngle += Math.toRadians(10);
            targetAngle = controller.NormaliseAngle(targetAngle);
        }

        if (gamepad1.y && !lastY) {
            targetAngle -= Math.toRadians(10);
            targetAngle = controller.NormaliseAngle(targetAngle);
        }

        if (gamepad1.b) {
            turret.Stop();
            return;
        }

        lastA = gamepad1.a;
        lastY = gamepad1.y;

        double currentAngle = controller.GetTurretAngle(turret.GetTicks());

        error = controller.AngleDifference(targetAngle, currentAngle);

        output = controller.Calculate(currentAngle ,error);
        turret.SetPower(output);
        Tele();
    }

    public void Tele()
    {
        telemetry.addData("Encoder Ticks", turret.GetTicks());
        telemetry.addData("Turret Angle", Math.toDegrees(controller.GetTurretAngle(turret.GetTicks())));
        telemetry.addData("Target Angle", Math.toDegrees(targetAngle));
        telemetry.addData("Error", Math.toDegrees(error));
        telemetry.addData("Output", output);

        telemetry.addLine();
        telemetry.addData("kP from constants", Constants.Turret.kP);
        telemetry.update();
    }

    //http://192.168.43.1:8080/dash


}
