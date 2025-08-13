// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.units.Units;
import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.LEDPattern;
import frc.robot.Constants.LEDConstants;
import edu.wpi.first.wpilibj.LEDPattern.GradientType;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.units.measure.Time;

public class LED extends SubsystemBase {
  
  private final AddressableLED m_led;
  private final AddressableLEDBuffer m_ledBuffer;

  public LED(int ledPort, int ledLength) {
    m_led = new AddressableLED(ledPort);
    m_ledBuffer = new AddressableLEDBuffer(ledLength);
    m_led.setLength(m_ledBuffer.getLength());
    m_led.start();
  }

  //apply a scrolling rainbow pattern to the LED's
  public void rainbow(){
    final LEDPattern m_rainbow = LEDPattern.rainbow(255, 128);
    final LEDPattern m_scrollingRainbow = m_rainbow.scrollAtAbsoluteSpeed(Units.MetersPerSecond.of(1), LEDConstants.kLED_SPACING);
    m_scrollingRainbow.applyTo(m_ledBuffer);
  }

  //apply a scrolling blue and yellow gradient pattern to the LED's
  public void mascot(){
    final LEDPattern m_mascot = LEDPattern.gradient(GradientType.kContinuous, Color.kBlue, Color.kYellow);
    final LEDPattern m_scrollingMascot = m_mascot.scrollAtAbsoluteSpeed(Units.MetersPerSecond.of(2), LEDConstants.kLED_SPACING);
    m_scrollingMascot.applyTo(m_ledBuffer);
  }

  public void blue(){
    final LEDPattern m_blue = LEDPattern.gradient(GradientType.kContinuous, Color.kBlue, Color.kWhite);
    final LEDPattern m_scrollingBlue = m_blue.scrollAtAbsoluteSpeed(Units.MetersPerSecond.of(2), LEDConstants.kLED_SPACING);
    m_scrollingBlue.applyTo(m_ledBuffer);
  }

  public void aligned(){
    final LEDPattern m_green = LEDPattern.gradient(GradientType.kContinuous, Color.kGreen, Color.kWhite);
    final LEDPattern m_scrollingGreen = m_green.scrollAtAbsoluteSpeed(Units.MetersPerSecond.of(2), LEDConstants.kLED_SPACING);
    m_scrollingGreen.applyTo(m_ledBuffer);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    m_led.setData(m_ledBuffer);
  }
}
