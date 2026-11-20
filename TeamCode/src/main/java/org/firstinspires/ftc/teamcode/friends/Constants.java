package org.firstinspires.ftc.teamcode.friends;

import com.acmerobotics.dashboard.config.Config;

@Config
public final class Constants {

    // SHOOTER
    public static class Shooter {

        public static double MAX_POWER = 1.0;
        public static double MIN_POWER = 0.07;
        public static double TICKS_PER_REV = 28.0;
        public static double RPM_TOLERANCE = 100.0;

        // PID
        public static double kP = 0.0;
        public static double kI = 0.0;
        public static double kD = 0.0;

        // Feedforward
        public static double kS = 0.0;
        public static double kV = 0.0;
        public static double kA = 0.0;
        public static double kG = 0.0;
        public static double iLimit = 0;

        // Shooting
        public static double TARGET_RPM = 3000.0;

        // Hood
        public static double CLOSE_HOOD = 0.0;
        public static double FAR_HOOD = 0.25;

        // Distance interpolation
        public static double CLOSE_DISTANCE = 20.0;
        public static double FAR_DISTANCE = 60.0;

        public static double RPM_LPF_GAIN = 0.2;
    }

    // INTAKE
    public static class Intake {
        public static int ballsBeforeRecovery = 0;
        public static int MaxBalls = 4;
    }

    // TURRET
    @Config
    public static class Turret {

        public static double kP = 0.3;
        public static double kI = 0.0;
        public static double kD = 0.0;

        public static double kS = 0.0;
        public static double kV = 0.0;
        public static double kA = 0.0;
        public static double kG = 0.0;
        public static double iLimit = 0;

        public static double MAX_POWER = 0.5;
        public static double TICKS_PER_CIRCLE = 8192;
    }
}