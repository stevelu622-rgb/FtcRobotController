package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp
public class GamePadPractice extends OpMode {
    @Override
    public void init(){

    }
    @Override
    public void loop(){
        double forwardSpeed = -gamepad1.left_stick_y / 2;
        double diffBetweenX = gamepad1.left_stick_x - gamepad1.right_stick_x;
        double sumOfTriggers = gamepad1.left_trigger + gamepad1.right_trigger;
        boolean leftBumper = gamepad1.left_bumper;

        telemetry.addData("left x", gamepad1.left_stick_x);
        telemetry.addData("left y", forwardSpeed);
        telemetry.addData("a",gamepad1.a);
        telemetry.addData("right x", gamepad1.right_stick_x);
        telemetry.addData("right y", gamepad1.right_stick_y);
        telemetry.addData("difference between x", diffBetweenX);
        telemetry.addData("Sum of Trigger", sumOfTriggers);

        if(gamepad1.left_bumper){
            telemetry.addLine("left bumper was pressed");
            telemetry.update();
        }
    }
}
