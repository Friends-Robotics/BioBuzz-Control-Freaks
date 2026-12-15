package org.firstinspires.ftc.teamcode.friends.tests;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.friends.Controllers.TurretController;
import org.firstinspires.ftc.teamcode.friends.subsystems.TurretSubsystem;
import org.firstinspires.ftc.teamcode.pedro.ConstantsForGameObjects;
import org.firstinspires.ftc.teamcode.pedro.PedroConstants;

@TeleOp
public class AutoTurretTest extends OpMode {

    //This uses the follower method for drive to see if we could use that
    TurretSubsystem turret;
    TurretController controller;
    Follower follower;
    @Override
    public void init()
    {
        follower = PedroConstants.create(hardwareMap);
        turret = new TurretSubsystem(hardwareMap);
        controller = new TurretController();
    }

    @Override
    public void loop()
    {
        double output = controller.Update(turret.GetTicks(), follower.pose(),
                ConstantsForGameObjects.ObjectPos.SouthRedGoal,
                ConstantsForGameObjects.ObjectPos.NorthRedGoal
        );
        turret.SetPower(output);

        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                gamepad1.right_stick_x,
                follower.pose().heading()
        );
        follower.manual(powers);
        follower.update();
    }

    //DrivePowers powers = ManualDrive.fieldCentric(
    //        -gamepad1.left_stick_y,
    //        gamepad1.left_stick_x,
    //        gamepad1.right_stick_x,
    //        follower.pose().heading()
    //);

}
