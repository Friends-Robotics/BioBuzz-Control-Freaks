package org.firstinspires.ftc.teamcode.Opmodes.Auto;

import static com.pedropathing.api.Paths.line;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.friends.Controllers.ShooterController;
import org.firstinspires.ftc.teamcode.friends.commands.FTCSpecific.FollowPathCommand;
import org.firstinspires.ftc.teamcode.friends.commands.FTCSpecific.Intake.IntakeCommand;
import org.firstinspires.ftc.teamcode.friends.commands.FTCSpecific.Shooter.ShootCommand;
import org.firstinspires.ftc.teamcode.friends.commands.FTCSpecific.Shooter.SpinUpShooterCommand;
import org.firstinspires.ftc.teamcode.friends.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.friends.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.friends.subsystems.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.pedro.PedroConstants;
import org.firstinspires.ftc.teamcode.pedroPathing.Paths.BluePaths;
import org.firstinspires.ftc.teamcode.pedroPathing.Paths.RedPaths;


import org.firstinspires.ftc.teamcode.friends.Constants;
import commands.Groups.DeadlineCommandGroup;
import commands.Groups.SequentialCommandGroup;

import commands.UtilCommands.TimeoutCommand;
import commands.base.Command;
import commands.base.CommandScheduler;

@Autonomous
public class AutoBlue extends OpMode {
    BluePaths paths;

    private Follower follower;
    CommandScheduler scheduler = new CommandScheduler();
    HardwareMap hardwareMap;

    ShooterSubsystem shooter;
    DriveSubsystem drive;
    IntakeSubsystem intake;

    ShooterController controller;


    Command auto = new SequentialCommandGroup(
            new ShootCommand(shooter, controller, intake,Constants.Shooter.TARGET_RPM),
            new FollowPathCommand(follower, paths.startIntake(), drive),
            new TimeoutCommand(new IntakeCommand(intake, 1), 3),
            new DeadlineCommandGroup(
                    new FollowPathCommand(follower, paths.intaketoShoot(), drive),
                    new SpinUpShooterCommand(shooter, controller, Constants.Shooter.TARGET_RPM)
            ),
            new ShootCommand(shooter, controller, intake,Constants.Shooter.TARGET_RPM),
            new FollowPathCommand(follower, paths.shoottoFlower(), drive),
            new TimeoutCommand(new IntakeCommand(intake, 1), 3),
            new DeadlineCommandGroup(
                    new FollowPathCommand(follower, paths.flowertoShoot(), drive),
                    new SpinUpShooterCommand(shooter, controller, Constants.Shooter.TARGET_RPM)
            ),
            new ShootCommand(shooter, controller, intake,Constants.Shooter.TARGET_RPM)
    );

    @Override
    public void init() {
        scheduler.cancelAll();
        drive = new DriveSubsystem(hardwareMap);
        intake = new IntakeSubsystem(hardwareMap);
        shooter = new ShooterSubsystem(hardwareMap);
        follower = PedroConstants.create(hardwareMap);
        follower.setPose(paths.start);
        follower.update();
    }
    @Override
    public void start() {
        scheduler.schedule(auto);
    }
    @Override
    public void loop() {
        follower.update();
        scheduler.run();
        HandleTelemetry();
    }
    void HandleTelemetry()
    {
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }

}
//noah is so cute i love him so much..
