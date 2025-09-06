import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class NicknameGenerator {
    // Статические счетчики для каждой длины
    private static final AtomicInteger beautifulWords3 = new AtomicInteger(0);
    private static final AtomicInteger beautifulWords4 = new AtomicInteger(0);
    private static final AtomicInteger beautifulWords5 = new AtomicInteger(0);
    
    // Генератор случайного текста
    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }
    
    // Проверка на палиндром
    private static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    
    // Проверка на одинаковые буквы
    private static boolean isSameLetters(String text) {
        if (text.isEmpty()) return true;
        char firstChar = text.charAt(0);
        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) != firstChar) {
                return false;
            }
        }
        return true;
    }
    
    // Проверка на возрастающий порядок букв
    private static boolean isAscendingOrder(String text) {
        if (text.length() <= 1) return true;
        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) < text.charAt(i - 1)) {
                return false;
            }
        }
        return true;
    }
    
    // Поток для проверки палиндромов
    private static class PalindromeChecker implements Runnable {
        private final String[] texts;
        
        public PalindromeChecker(String[] texts) {
            this.texts = texts;
        }
        
        @Override
        public void run() {
            for (String text : texts) {
                if (isPalindrome(text)) {
                    int length = text.length();
                    if (length == 3) {
                        beautifulWords3.incrementAndGet();
                    } else if (length == 4) {
                        beautifulWords4.incrementAndGet();
                    } else if (length == 5) {
                        beautifulWords5.incrementAndGet();
                    }
                }
            }
        }
    }
    
    // Поток для проверки одинаковых букв
    private static class SameLettersChecker implements Runnable {
        private final String[] texts;
        
        public SameLettersChecker(String[] texts) {
            this.texts = texts;
        }
        
        @Override
        public void run() {
            for (String text : texts) {
                if (isSameLetters(text)) {
                    int length = text.length();
                    if (length == 3) {
                        beautifulWords3.incrementAndGet();
                    } else if (length == 4) {
                        beautifulWords4.incrementAndGet();
                    } else if (length == 5) {
                        beautifulWords5.incrementAndGet();
                    }
                }
            }
        }
    }
    
    // Поток для проверки возрастающего порядка
    private static class AscendingOrderChecker implements Runnable {
        private final String[] texts;
        
        public AscendingOrderChecker(String[] texts) {
            this.texts = texts;
        }
        
        @Override
        public void run() {
            for (String text : texts) {
                if (isAscendingOrder(text)) {
                    int length = text.length();
                    if (length == 3) {
                        beautifulWords3.incrementAndGet();
                    } else if (length == 4) {
                        beautifulWords4.incrementAndGet();
                    } else if (length == 5) {
                        beautifulWords5.incrementAndGet();
                    }
                }
            }
        }
    }
    
    public static void main(String[] args) {
        // Генерация 100 000 текстов
        Random random = new Random();
        String[] texts = new String[100_000];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("abc", 3 + random.nextInt(3));
        }
        
        System.out.println("Сгенерировано " + texts.length + " текстов");
        
        // Создание и запуск потоков
        Thread palindromeThread = new Thread(new PalindromeChecker(texts));
        Thread sameLettersThread = new Thread(new SameLettersChecker(texts));
        Thread ascendingOrderThread = new Thread(new AscendingOrderChecker(texts));
        
        // Запуск всех потоков
        palindromeThread.start();
        sameLettersThread.start();
        ascendingOrderThread.start();
        
        // Ожидание завершения всех потоков
        try {
            palindromeThread.join();
            sameLettersThread.join();
            ascendingOrderThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Вывод результатов
        System.out.println("Красивых слов с длиной 3: " + beautifulWords3.get() + " шт");
        System.out.println("Красивых слов с длиной 4: " + beautifulWords4.get() + " шт");
        System.out.println("Красивых слов с длиной 5: " + beautifulWords5.get() + " шт");
    }
}
