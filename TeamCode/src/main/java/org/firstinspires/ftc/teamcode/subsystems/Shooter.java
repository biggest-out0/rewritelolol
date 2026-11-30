package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.VoltageSensor;

public class Shooter {
    private final DcMotorEx shooter;
    VoltageSensor voltageSensor;

    public Shooter(HardwareMap hardwareMap, VoltageSensor voltageSensor) {
        this.voltageSensor = voltageSensor;
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public static double kS = 0.0, kV = 0.0, kP = 0.0;
    public static double nominalVoltage = 12.0;
    public static int setPoint = 0;

    public double getVelocity() {
        return shooter.getVelocity();
    }

    public void shoot() {
        double power = (kV * getVelocity()) + (kP * (setPoint - getVelocity())) + kS;
        power *= nominalVoltage / voltageSensor.getVoltage();
        shooter.setPower(power);
    }
    public void test() {
        shooter.setPower(1);
    }
    public void off() {
        shooter.setPower(0);
    }
}
