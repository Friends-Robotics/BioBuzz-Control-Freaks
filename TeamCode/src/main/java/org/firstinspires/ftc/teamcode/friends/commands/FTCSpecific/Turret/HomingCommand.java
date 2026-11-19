package org.firstinspires.ftc.teamcode.friends.commands.FTCSpecific.Turret;

import org.firstinspires.ftc.teamcode.friends.subsystems.TurretSubsystem;

import java.util.Set;

import commands.base.Command;
import commands.base.Subsystem;

public class HomingCommand implements Command {

    private final TurretSubsystem turret;

    private final double HOMING_POWER = 0.2;
    private final long TIMEOUT_MS = 3000;

    private long startTime;
    private boolean homingFailed;

    public HomingCommand(TurretSubsystem turret) {
        this.turret = turret;
    }

    @Override
    public void initialize() {
        startTime = System.currentTimeMillis();
        homingFailed = false;
    }

    @Override
    public void execute() {

        if (turret.IsAtHome()) {
            turret.SetHominngSuccess();
            return;
        }

        if (System.currentTimeMillis() - startTime >= TIMEOUT_MS) {
            homingFailed = true;
            return;
        }

        turret.SetPower(HOMING_POWER);
    }

    @Override
    public boolean isFinished() {
        return turret.IsAtHome() || homingFailed;
    }

    @Override
    public void end(boolean interrupted) {
        turret.Stop();
    }

    @Override
    public Set<Subsystem> getRequirements() {
        return Set.of(turret);
    }
}