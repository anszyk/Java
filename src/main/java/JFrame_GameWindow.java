import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;

public class JFrame_GameWindow extends JFrame { //Наследуемся от JFrame, чтобы получить готовое окно Windows

    private static JFrame_GameWindow game_window; //Ссылка на само окно (чтобы можно было настраивать его в main)

    private static long last_frame_time;
    //Храним время предыдущего кадра, чтобы вычислить, сколько прошло времени до текущего(long целочисленная для больших значений)

    private static Image background;
    private static Image game_over;
    private static Image drop;
    private static float drop_left = 200; //Координата X для левого верхнего угла картинки капли
    private static float drop_top = -100; //Координата Y для левого верхнего угла картинки капли
    private static float drop_v = 200; //Скорость падения: сколько пикселей капля пролетает за 1 секунду
    private static int score; //переменная для хранения очков


    public static void main(String[] args) throws IOException { //IOException разрешаем программе выбросить ошибку, если картинки не найдутся

        //Загружаем картинки из папки resources в память
        background = ImageIO.read(JFrame_GameWindow.class.getResourceAsStream("back.jpg"));
        game_over = ImageIO.read(JFrame_GameWindow.class.getResourceAsStream("game_over.png"));
        drop = ImageIO.read(JFrame_GameWindow.class.getResourceAsStream("drop.png"));

        //Создаем и настраиваем окно
        game_window = new JFrame_GameWindow(); //создаем окно
        game_window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); //Программа завершится при закрытии окна
        game_window.setLocation(200, 100); //Позиция окна на экране монитора
        game_window.setSize(1200, 600); //Размер окна
        game_window.setResizable(false); //Запрещаем растягивать окно

        last_frame_time = System.nanoTime(); //Засекаем время старта игры

        GameField game_field = new GameField(); //Создаем "холст" (панель)
        game_window.addMouseListener(new MouseAdapter() { //чтение события мыши
            @Override
            public void mousePressed(MouseEvent e) { //метод будет вызываться когда произойдет нажатие на кнопку мыши
                // (из объекта MouseEvent e можно получить координаты клика мышкой)
                //super.mousePressed(e); не нужна строка
                int x = e.getX();
                int y = e.getY();
                float drop_right = drop_left + drop.getWidth(null); //посчитаем правую нижнюю границу капли(getWidth ширина капли)
                float drop_bottom = drop_top + drop.getHeight(null); //посчитаем ижнюю нижнюю границу капли(getHeight высота капли)
                boolean is_drop = x >= drop_left && x <= drop_right && y >= drop_top && y <= drop_bottom; //попадает ли точка XY в нашу каплю
                if(is_drop){ //если условие верно
                    drop_top = -100; //откидываем каплю по вертикали в точку -100
                    drop_left = (int)(Math.random() * (game_field.getWidth() - drop.getWidth(null))); // откидываем по горизонтали в рандомную точку(ширина холста - ширина капли)
                    drop_v = drop_v + 20;//увеличиваем скорость капли
                    score++; //каждый клик мыши к score прибавляем 1
                    game_window.setTitle("Score: " + score);
                }
            }
        });
        game_window.add(game_field); //Кладем холст внутрь окна
        game_window.setVisible(true); //Показываем окно на экране
    }

    private static void onRepaint(Graphics g) { //с помощью объекта класса Graphics рисуется граф. компонент

        long current_time = System.nanoTime(); //Смотрим текущее время
        float delta_time = (current_time - last_frame_time) * 0.000000001f; //Вычисляем, сколько секунд прошло с прошлого кадра (дельта) в секундах

        //обновляем время прошлого кадра на текущее
        last_frame_time = current_time;

        drop_top = drop_top + drop_v * delta_time; //Двигаем каплю вертикально: старая координата + (скорость * время)
        g.drawImage(background, 0, 0, null);
        g.drawImage(drop, (int)drop_left, (int)drop_top, 150,151 ,null);//Приводим float к int, потому что drawImage работает только с целыми пикселями

        if(drop_top > game_window.getHeight()) g.drawImage(game_over, 280, 120, null); //если капля ушла за границы экрана, то выводим game over
    }

    private static class GameField extends JPanel { //Вложенный класс-холст. Наследуемся от JPanel, чтобы получить возможность рисовать

        @Override //Переопределяем стандартный метод отрисовки панели
        protected void paintComponent(Graphics g) { //управляет порядком действий(отрисуй, очисти, перерисуй)
            super.paintComponent(g); //Очищаем холст от предыдущего кадра (стираем старую каплю)
            //super дает получить доступ к методу paintComponent из класса JPanel
            onRepaint(g); //метод, который рисует фон и каплю на новых местах
            repaint(); //Просим Java перерисовать панель снова --метод по наследству от JPanel
        }
    }
}