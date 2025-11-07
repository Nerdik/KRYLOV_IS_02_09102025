// Написать консольную игру “угадай число”. Рандомно генерируем число от 0 до 10.
// Пользователю дается 3 попытки угадать его.
// При каждой попытке компьютер должен сообщить, больше или меньше загаданное число. 
// После победы /проигрыша выводится запрос: “Повторить игру еще раз? 1 - да/0 - нет” (1 - повторить, 0 - нет)

import java.util.Scanner;
import java.util.Random;

public class Main {
    private static Scanner sc = new Scanner(System.in); 
    
    public static void main(String[] args) {    
        System.out.println("Игра 'Угадай число!'");      
        
        do {
            gameRound();

        } while (askToPlayNewGame());

        sc.close();
    }


    public static void gameRound() {
        System.out.println("У вас есть 3 попытки угадать число от 0 до 10.");    

        Random random = new Random();
        int newRandom = random.nextInt(11);

        int i = 1;

        do {
            boolean victory = choiceTry(newRandom);

            if (victory) {
                System.out.println("Победа!");
                break;
            } else if (i < 3){
                System.out.println("Вы не угадали, попробуйте еще раз!");
                i++;
            } else {
                System.out.println("Попытки закончились. Вы проиграли!");
                break;
            }

        } while (i < 4);
    }


    public static boolean choiceTry(int randomNumber) {
        System.out.print("Введите число: ");

        int userNumberChoice = sc.nextInt();

        if (randomNumber == userNumberChoice) {
            return true;
        } else if (randomNumber > userNumberChoice) {
            System.out.println("Загаданное число больше!");
            return false;
        } else {
            System.out.println("Загаданное число меньше!");
            return false;
        }
    }


    public static boolean askToPlayNewGame() {      
        int userRoundChoice;

        do {
            System.out.println("Повторить игру еще раз? 1 - да/0 - нет");

            userRoundChoice = sc.nextInt();
            
            if (userRoundChoice == 1) {
                return true;
            } else if (userRoundChoice == 0) {
                return false;
            }

            System.out.println("Неверный ввод!");

        } while (true);
    }
}

