package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.math.Pose;

public final class PosGameObjects {

    public final Pose SouthRedGoal = new Pose(57.58, 52.4);
    public final Pose NorthRedGoal = new Pose(57.58, 87.48);
    public final Pose SouthBlueGoal = new Pose(84.29, 53.34);
    public final Pose NorthBlueGoal = new Pose(84.29, 80.46);

    //Note: When goals are tipping the Y coordinate will change slightly
    // so these Poses are from the centre of the goal and is a rough starting point for odometry
}
