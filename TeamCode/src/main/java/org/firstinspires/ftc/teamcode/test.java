package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name="Test")
public class test extends OpMode {
    @Override
    public void init() {
        telemetry.addLine("hello");
        telemetry.addData("num", 8);
        telemetry.update();
    }

    @Override
    public void loop() {
        if (gamepad1.b){
            telemetry.addLine("B is pressed");
            telemetry.update();
        }
    }
}
