package storage;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME =
            "students.txt";

    // SAVE STUDENTS
    public static void saveStudents(
            ArrayList<String[]> students
    ) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(FILE_NAME)
                    );

            for(String[] student : students) {

                writer.write(

                        student[0] + "," +

                                student[1] + "," +

                                student[2] + "," +

                                student[3] + "," +

                                student[4]
                );

                writer.newLine();
            }

            writer.close();

        }

        catch(IOException e) {

            e.printStackTrace();
        }
    }

    // LOAD STUDENTS
    public static ArrayList<String[]> loadStudents() {

        ArrayList<String[]> students =
                new ArrayList<>();

        try {

            File file =
                    new File(FILE_NAME);

            // CREATE FILE IF NOT EXISTS
            if(!file.exists()) {

                file.createNewFile();
            }

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(FILE_NAME)
                    );

            String line;

            while((line = reader.readLine()) != null) {

                String[] student =
                        line.split(",");

                // FIX OLD DATA FORMAT
                if(student.length == 4) {

                    students.add(
                            new String[] {

                                    student[0],

                                    student[1],

                                    student[2],

                                    student[3],

                                    "0"
                            }
                    );
                }

                // CORRECT FORMAT
                else if(student.length >= 5) {

                    students.add(
                            new String[] {

                                    student[0],

                                    student[1],

                                    student[2],

                                    student[3],

                                    student[4]
                            }
                    );
                }
            }

            reader.close();
        }

        catch(IOException e) {

            e.printStackTrace();
        }

        return students;
    }
}