package com.example.infomessage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Главное приложение Info Message
 * Показывает информационное окно на 5 секунд, затем диалог завершения
 */
public class InfoMessageApp {
    
    private static JFrame infoFrame;
    private static Timer timer;
    
    public static void main(String[] args) {
        // Устанавливаем Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Запускаем в EDT
        SwingUtilities.invokeLater(() -> {
            showInfoWindow();
            startTimer();
        });
    }
    
    /**
     * Показывает информационное окно
     */
    private static void showInfoWindow() {
        infoFrame = new JFrame("Информационное сообщение");
        infoFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        infoFrame.setSize(400, 200);
        infoFrame.setLocationRelativeTo(null);
        
        // Создаем панель с информацией
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Иконка информации
        JLabel iconLabel = new JLabel("ℹ");
        iconLabel.setFont(new Font("Arial", Font.BOLD, 48));
        iconLabel.setHorizontalAlignment(JLabel.CENTER);
        iconLabel.setForeground(new Color(0, 120, 215));
        
        // Текст сообщения
        JLabel messageLabel = new JLabel("<html><div style='text-align: center;'>" +
            "<h3>Выполняется проверка...</h3>" +
            "<p>Пожалуйста, подождите.</p>" +
            "<p>Через 5 секунд будет показан результат.</p>" +
            "</div></html>", JLabel.CENTER);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        // Панель с иконкой и текстом
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.add(iconLabel, BorderLayout.NORTH);
        contentPanel.add(messageLabel, BorderLayout.CENTER);
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        infoFrame.add(panel);
        infoFrame.setVisible(true);
    }
    
    /**
     * Запускает таймер на 5 секунд
     */
    private static void startTimer() {
        timer = new Timer(5000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Закрываем информационное окно
                infoFrame.dispose();
                
                // Показываем диалог завершения
                showCompletionDialog();
                
                // Останавливаем таймер
                timer.stop();
            }
        });
        
        timer.setRepeats(false); // Запускаем только один раз
        timer.start();
    }
    
    /**
     * Показывает диалоговое окно завершения
     */
    private static void showCompletionDialog() {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(
                null,
                "Проверка окончена!\n\n" +
                "Все операции выполнены успешно.\n" +
                "Спасибо за ожидание.",
                "Результат проверки",
                JOptionPane.INFORMATION_MESSAGE
            );
            
            // Завершаем программу после закрытия диалога
            System.exit(0);
        });
    }
}
