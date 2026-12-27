package com.javaii.sms;
import com.javaii.sms.ui.MainFrame;

import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        SwingUtilities.invokeLater(()->{
            new MainFrame();
        });
    }
}
