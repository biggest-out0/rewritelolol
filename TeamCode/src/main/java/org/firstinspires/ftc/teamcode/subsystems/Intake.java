package org.firstinspires.ftc.teamcode.subsystems;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.hardware.actuators.NextMotor;

public class Intake implements Mechanism {
    NextMotor intake = new NextMotor("intake");
    public static double power;
    public enum IntakeMODE{
        ON,
        REVERSE,
        OFF
    }
    public static IntakeMODE mode = IntakeMODE.OFF;

    @Override
    public void periodic(){
        switch (mode) {
            case OFF:
                power = 0;
                break;

            case ON:
                power = 1;
                break;

            case REVERSE:
                power = -1;
                break;
        }
        intake.setThrottle(power);
    }
}
