package org.firstinspires.ftc.teamcode.friends.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

import commands.base.Subsystem;

public class IntakeSubsystem implements Subsystem {
    private final DcMotorEx intakeMotor;

    public static final double INTAKE_POWER = 0.75;
    public static final double OUTTAKE_POWER = 0.75;
    public static final double JAMMED_CURRENT = 3.75; // In AMPS

    public IntakeSubsystem(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotorEx.class,"IM");
        intakeMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        intakeMotor.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void intake() {
        intakeMotor.setPower(INTAKE_POWER);
    }

    public void outtake() {
        intakeMotor.setPower(-OUTTAKE_POWER);
    }

    public boolean isJammed() {
        return intakeMotor.getCurrent(CurrentUnit.AMPS) > JAMMED_CURRENT;
    }

    public void stop() {
        intakeMotor.setPower(0);
    }
}
