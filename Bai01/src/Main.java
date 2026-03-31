public class Main{
    public static void main(String[] args) {
            String str = new String();
            long time_start_str = System.currentTimeMillis();
            for (int i = 1; i <= 100000; i++){
                str = str + "Hello";
            }
            long time_end_str = System.currentTimeMillis();
            System.out.println("String time: " + (time_end_str - time_start_str));

            StringBuffer bufferstr = new StringBuffer();
            long time_start_bufferstr = System.currentTimeMillis();
            for (int i = 1; i <= 100000; i++) bufferstr.append("Hello");
            long time_end_bufferstr = System.currentTimeMillis();
            System.out.println("StringBuffer time: " + (time_end_bufferstr - time_start_bufferstr));

            String textString = new String("Java rất thú vị! Bạn có thích học Java không? Hãy cố gắng viết code Java mỗi ngày nhé.");
            System.out.println(textString);
            
            int count = 1;
            for (int i = 0; i < textString.length(); i++){
                char c= textString.charAt(i);

                if (c == '.' || c == '?' ||  c == '!') count++;
            }

            System.out.println("Number of sentences: " + count);

            String newtext = textString.replace("Java", "Python");
            System.out.println("New text: " + newtext);

    }
}   