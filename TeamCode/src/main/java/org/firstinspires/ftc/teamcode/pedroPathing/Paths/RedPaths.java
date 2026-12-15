package org.firstinspires.ftc.teamcode.pedroPathing.Paths;


import static com.pedropathing.api.Paths.*;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class RedPaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.5, 9.5, 90);
    private final Pose startIntake = poseFactory.of(7.8, 7.8195, 270);
    private final Pose startIntakeControl1 = poseFactory.of(9.9, 44.5, 0);
    private final Pose intaketoShoot = poseFactory.of(58.5, 131.5, 270);
    private final Pose intaketoShootControl1 = poseFactory.of(19.4213, 97.3835, 0);
    private final Pose shoottoFlower = poseFactory.of(47.5405, 132.2159, 90);
    private final Pose shoottoFlowerControl1 = poseFactory.of(50.6518, 118.3738, 0);
    private final Pose flowertoShoot = poseFactory.of(58.5, 131.5, 90);
    private final Pose flowertoShootControl1 = poseFactory.of(47.103, 113.1146, 0);
    private final Pose pivot = poseFactory.of(58.5, 131.5, 270);

    public Path startIntake() {
        return Paths.curve(start, startIntakeControl1, startIntake).linear(start, startIntake);
    }

    public Path intaketoShoot() {
        return Paths.curve(startIntake, intaketoShootControl1, intaketoShoot).constant(intaketoShoot);
    }

    public Path shoottoFlower() {
        return Paths.curve(intaketoShoot, shoottoFlowerControl1, shoottoFlower).constant(shoottoFlower);
    }

    public Path flowertoShoot() {
        return Paths.curve(shoottoFlower, flowertoShootControl1, flowertoShoot).constant(flowertoShoot);
    }

    public Path pivot() {
        return Paths.line(flowertoShoot, pivot).constant(pivot);
    }
}

