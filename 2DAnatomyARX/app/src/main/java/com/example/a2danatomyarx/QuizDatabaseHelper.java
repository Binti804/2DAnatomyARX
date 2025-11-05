package com.example.a2danatomyarx;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class QuizDatabaseHelper extends SQLiteOpenHelper {

    // Database Info
    private static final String DATABASE_NAME = "quiz.db";
    private static final int DATABASE_VERSION = 2;

    // Table Names
    public static final String TABLE_QUESTIONS = "questions";
    public static final String TABLE_SCORES = "scores";

    public static final String TABLE_USER_ANSWERED_QUESTIONS = "user_answered_questions";
    public static final String COLUMN_UAQ_ID = "_id";
    public static final String COLUMN_UAQ_USERNAME = "username";
    public static final String COLUMN_UAQ_QUESTION_ID = "question_id";

    // Questions Table Columns
    public static final String COLUMN_QUESTION_ID = "_id";
    public static final String COLUMN_QUESTION = "question";
    public static final String COLUMN_OPTION1 = "option1";
    public static final String COLUMN_OPTION2 = "option2";
    public static final String COLUMN_OPTION3 = "option3";
    public static final String COLUMN_OPTION4 = "option4";
    public static final String COLUMN_CORRECT_OPTION = "correct_option"; // Store 1, 2, 3, or 4

    // Scores Table Columns
    public static final String COLUMN_SCORE_ID = "_id";
    public static final String COLUMN_USERNAME = "username";
    public static final String COLUMN_SCORE = "score";
    public static final String COLUMN_TIMESTAMP = "timestamp"; // To store when the score was recorded

    public QuizDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // SQL statement to create questions table
        String CREATE_QUESTIONS_TABLE = "CREATE TABLE " + TABLE_QUESTIONS + "("
                + COLUMN_QUESTION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_QUESTION + " TEXT,"
                + COLUMN_OPTION1 + " TEXT,"
                + COLUMN_OPTION2 + " TEXT,"
                + COLUMN_OPTION3 + " TEXT,"
                + COLUMN_OPTION4 + " TEXT,"
                + COLUMN_CORRECT_OPTION + " INTEGER" + ")"; // Correct option as an integer (1-4)
        db.execSQL(CREATE_QUESTIONS_TABLE);

        // SQL statement to create scores table
        String CREATE_SCORES_TABLE = "CREATE TABLE " + TABLE_SCORES + "("
                + COLUMN_SCORE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_USERNAME + " TEXT,"
                + COLUMN_SCORE + " INTEGER,"
                + COLUMN_TIMESTAMP + " DATETIME DEFAULT CURRENT_TIMESTAMP" + ")";
        db.execSQL(CREATE_SCORES_TABLE);


        // NEW: SQL statement to create user_answered_questions table
        String CREATE_USER_ANSWERED_QUESTIONS_TABLE = "CREATE TABLE " + TABLE_USER_ANSWERED_QUESTIONS + "("
                + COLUMN_UAQ_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_UAQ_USERNAME + " TEXT NOT NULL,"
                + COLUMN_UAQ_QUESTION_ID + " INTEGER NOT NULL,"
                + "UNIQUE(" + COLUMN_UAQ_USERNAME + ", " + COLUMN_UAQ_QUESTION_ID + ") ON CONFLICT IGNORE,"
                + "FOREIGN KEY(" + COLUMN_UAQ_QUESTION_ID + ") REFERENCES " + TABLE_QUESTIONS + "(" + COLUMN_QUESTION_ID + ") ON DELETE CASCADE" + ")";
        db.execSQL(CREATE_USER_ANSWERED_QUESTIONS_TABLE);

        // Populate initial questions (seed data)
        addInitialQuestions(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop older tables if they exist
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUESTIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SCORES);
        // Create tables again
        onCreate(db);
    }

    /**
     * Helper method to add initial questions to the database.
     * This is called only when the database is first created.
     */
    private void addInitialQuestions(SQLiteDatabase db) {
        // Anatomy Quiz Questions
        // Q1
        addQuestion(db, "What is the largest organ in the human body?", "Skin", "Heart", "Brain", "Liver", 1);
        // Q2
        addQuestion(db, "Which part of the brain is responsible for balance and coordination?", "Cerebrum", "Cerebellum", "Brainstem", "Thalamus", 2);
        // Q3
        addQuestion(db, "How many chambers does the human heart have?", "2", "3", "4", "5", 3);
        // Q4
        addQuestion(db, "What is the primary function of red blood cells?", "Fight infection", "Clot blood", "Carry oxygen", "Produce antibodies", 3);
        // Q5
        addQuestion(db, "Which bone is commonly known as the 'kneecap'?", "Femur", "Tibia", "Patella", "Fibula", 3);
        // Q6
        addQuestion(db, "What acid is found in the human stomach?", "Sulphuric acid", "Hydrochloric acid", "Nitric acid", "Citric acid", 2);
        // Q7
        addQuestion(db, "Which of the following is NOT part of the axial skeleton?", "Skull", "Rib cage", "Pelvis", "Vertebral column", 3);
        // Q8
        addQuestion(db, "Where is insulin produced in the human body?", "Liver", "Kidney", "Pancreas", "Spleen", 3);
        // Q9
        addQuestion(db, "What is the main function of the small intestine?", "Absorb water", "Digest food", "Absorb nutrients", "Produce bile", 3);
        // Q10
        addQuestion(db, "Which blood vessel carries oxygenated blood away from the heart?", "Vena Cava", "Pulmonary Artery", "Aorta", "Pulmonary Vein", 3);

        // Q11
        addQuestion(db, "What is the powerhouse of the cell?", "Nucleus", "Mitochondria", "Ribosome", "Endoplasmic Reticulum", 2);
        // Q12
        addQuestion(db, "Which gas do humans breathe out?", "Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen", 3);
        // Q13
        addQuestion(db, "What is the name of the long bone in the upper arm?", "Radius", "Ulna", "Humerus", "Femur", 3);
        // Q14
        addQuestion(db, "Which part of the eye is responsible for color vision?", "Pupil", "Cornea", "Retina", "Lens", 3);
        // Q15
        addQuestion(db, "How many bones are in the adult human body?", "206", "300", "150", "250", 1);
        // Q16
        addQuestion(db, "What is the scientific name for the voice box?", "Pharynx", "Larynx", "Trachea", "Esophagus", 2);
        // Q17
        addQuestion(db, "Which organ produces bile?", "Pancreas", "Gallbladder", "Stomach", "Liver", 4);
        // Q18
        addQuestion(db, "What is the primary component of bones?", "Water", "Calcium", "Iron", "Protein", 2);
        // Q19
        addQuestion(db, "Which type of muscle is found in the walls of internal organs like the intestines and stomach?", "Skeletal muscle", "Cardiac muscle", "Smooth muscle", "Voluntary muscle", 3);
        // Q20
        addQuestion(db, "What connects bone to bone?", "Tendon", "Ligament", "Cartilage", "Muscle", 2);

        // Q21
        addQuestion(db, "Which part of the eye focuses light onto the retina?", "Iris", "Pupil", "Lens", "Cornea", 3);
        // Q22
        addQuestion(db, "What is the largest artery in the human body?", "Pulmonary artery", "Carotid artery", "Femoral artery", "Aorta", 4);
        // Q23
        addQuestion(db, "Which organ filters blood and produces urine?", "Liver", "Spleen", "Kidney", "Pancreas", 3);
        // Q24
        addQuestion(db, "What is the main function of the large intestine?", "Digestion of food", "Absorption of nutrients", "Absorption of water", "Production of enzymes", 3);
        // Q25
        addQuestion(db, "Which type of joint allows for the widest range of motion?", "Hinge joint", "Pivot joint", "Ball-and-socket joint", "Gliding joint", 3);
        // Q26
        addQuestion(db, "The tibia is the larger of the two bones in which part of the body?", "Forearm", "Upper arm", "Thigh", "Lower leg", 4);
        // Q27
        addQuestion(db, "What are the tiny air sacs in the lungs where gas exchange occurs?", "Bronchi", "Trachea", "Alveoli", "Bronchioles", 3);
        // Q28
        addQuestion(db, "Which hormone regulates blood sugar levels?", "Thyroxine", "Estrogen", "Insulin", "Adrenaline", 3);
        // Q29
        addQuestion(db, "What is the protective outer layer of the brain called?", "Meninges", "Cortex", "Cerebellum", "Spinal cord", 1);
        // Q30
        addQuestion(db, "Which blood component is responsible for clotting?", "Red blood cells", "White blood cells", "Platelets", "Plasma", 3);

        // Q31
        addQuestion(db, "What is the primary muscle used for breathing?", "Diaphragm", "Intercostal muscles", "Abdominal muscles", "Pectoralis major", 1);
        // Q32
        addQuestion(db, "Which part of the digestive system absorbs most nutrients?", "Stomach", "Large intestine", "Small intestine", "Esophagus", 3);
        // Q33
        addQuestion(db, "What is the medical term for the collarbone?", "Scapula", "Clavicle", "Sternum", "Humerus", 2);
        // Q34
        addQuestion(db, "Which type of blood cell fights infection?", "Erythrocyte", "Thrombocyte", "Leukocyte", "Platelet", 3);
        // Q35
        addQuestion(db, "Where are the vocal cords located?", "Pharynx", "Trachea", "Larynx", "Bronchi", 3);
        // Q36
        addQuestion(db, "What is the longest bone in the human body?", "Tibia", "Fibula", "Humerus", "Femur", 4);
        // Q37
        addQuestion(db, "Which organ produces stomach acid?", "Pancreas", "Small Intestine", "Stomach", "Liver", 3);
        // Q38
        addQuestion(db, "What is the name of the bone in the lower jaw?", "Maxilla", "Zygomatic bone", "Mandible", "Nasal bone", 3);
        // Q39
        addQuestion(db, "Which structure connects muscles to bones?", "Ligament", "Tendon", "Cartilage", "Fascia", 2);
        // Q40
        addQuestion(db, "What is the functional unit of the kidney?", "Nephron", "Alveolus", "Neuron", "Hepatocyte", 1);

        // Q41
        addQuestion(db, "Which chamber of the heart pumps oxygenated blood to the body?", "Right atrium", "Left atrium", "Right ventricle", "Left ventricle", 4);
        // Q42
        addQuestion(db, "What is the largest gland in the human body?", "Pancreas", "Thyroid", "Adrenal gland", "Liver", 4);
        // Q43
        addQuestion(db, "Which part of the ear is responsible for balance?", "Cochlea", "Eardrum", "Semicircular canals", "Ossicles", 3);
        // Q44
        addQuestion(db, "What is the main function of the gallbladder?", "Produce bile", "Store bile", "Filter blood", "Produce insulin", 2);
        // Q45
        addQuestion(db, "Which system is responsible for producing hormones?", "Nervous system", "Digestive system", "Endocrine system", "Lymphatic system", 3);
        // Q46
        addQuestion(db, "What covers the end of bones in a joint?", "Ligament", "Tendon", "Cartilage", "Marrow", 3);
        // Q47
        addQuestion(db, "Which section of the spine is in the neck?", "Thoracic", "Lumbar", "Cervical", "Sacral", 3);
        // Q48
        addQuestion(db, "The epidermis is the outermost layer of which organ?", "Brain", "Heart", "Skin", "Liver", 3);
        // Q49
        addQuestion(db, "Which component of blood is primarily water?", "Red blood cells", "White blood cells", "Platelets", "Plasma", 4);
        // Q50
        addQuestion(db, "What is the scientific name for the shoulder blade?", "Clavicle", "Sternum", "Scapula", "Humerus", 3);

        // Q51
        addQuestion(db, "Which part of the brain controls voluntary movements?", "Cerebellum", "Brainstem", "Cerebrum", "Thalamus", 3);
        // Q52
        addQuestion(db, "What is the role of ribosomes in a cell?", "Energy production", "Protein synthesis", "Waste disposal", "Cell division", 2);
        // Q53
        addQuestion(db, "Which blood type is considered the 'universal recipient'?", "A+", "O-", "AB+", "B+", 3);
        // Q54
        addQuestion(db, "What is the process of breaking down food into nutrients called?", "Respiration", "Circulation", "Digestion", "Excretion", 3);
        // Q55
        addQuestion(db, "Which teeth are designed for tearing food?", "Incisors", "Molars", "Canines", "Premolars", 3);
        // Q56
        addQuestion(db, "What is the thin membrane covering the lungs?", "Pericardium", "Peritoneum", "Pleura", "Meninges", 3);
        // Q57
        addQuestion(db, "Which structure produces male reproductive cells?", "Prostate gland", "Seminal vesicle", "Testis", "Epididymis", 3);
        // Q58
        addQuestion(db, "Where does fertilization typically occur in the human female reproductive system?", "Ovary", "Uterus", "Vagina", "Fallopian tube", 4);
        // Q59
        addQuestion(db, "What is the name of the bone that makes up the forehead?", "Parietal bone", "Temporal bone", "Frontal bone", "Occipital bone", 3);
        // Q60
        addQuestion(db, "Which gland is often referred to as the 'master gland' of the endocrine system?", "Thyroid gland", "Adrenal gland", "Pituitary gland", "Pancreas", 3);
    }


    private void addQuestion(SQLiteDatabase db, String question, String opt1, String opt2, String opt3, String opt4, int correctOpt) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_QUESTION, question);
        values.put(COLUMN_OPTION1, opt1);
        values.put(COLUMN_OPTION2, opt2);
        values.put(COLUMN_OPTION3, opt3);
        values.put(COLUMN_OPTION4, opt4);
        values.put(COLUMN_CORRECT_OPTION, correctOpt);
        db.insert(TABLE_QUESTIONS, null, values);
    }

    /**
     * Method to get all questions from the database.
     */
    public List<QuestionItem> getAllQuestions() {
        List<QuestionItem> questionList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_QUESTIONS, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUESTION_ID));
                String question = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_QUESTION));
                String option1 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION1));
                String option2 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION2));
                String option3 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION3));
                String option4 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION4));
                int correctOption = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_CORRECT_OPTION));

                questionList.add(new QuestionItem(id, question, option1, option2, option3, option4, correctOption));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return questionList;
    }

    /**
     * Method to insert a user's score into the database.
     */
    public long addScore(String username, int score) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_SCORE, score);
        // TIMESTAMP column will automatically use CURRENT_TIMESTAMP
        long id = db.insert(TABLE_SCORES, null, values);
        db.close();
        return id; // Returns the row ID of the newly inserted row, or -1 if an error occurred
    }

    /**
     * Method to get all scores from the database, sorted by score in descending order.
     */
    public List<ScoreItem> getAllScores() {
        List<ScoreItem> scoreList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        // Order by score DESC for highest score first
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_SCORES + " ORDER BY " + COLUMN_SCORE + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SCORE_ID));
                String username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME));
                int score = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SCORE));
                String timestamp = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIMESTAMP));

                scoreList.add(new ScoreItem(id, username, score, timestamp));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return scoreList;




    }

    public void recordAnsweredQuestions(String username, List<Integer> questionIds) {
        SQLiteDatabase db = this.getWritableDatabase();
        // We use beginTransaction and setTransactionSuccessful for efficiency and atomicity
        db.beginTransaction();
        try {
            for (Integer questionId : questionIds) {
                ContentValues values = new ContentValues();
                values.put(COLUMN_UAQ_USERNAME, username);
                values.put(COLUMN_UAQ_QUESTION_ID, questionId);
                // The UNIQUE constraint in onCreate will prevent duplicate entries for same user/question
                db.insert(TABLE_USER_ANSWERED_QUESTIONS, null, values);
            }
            db.setTransactionSuccessful(); // Mark the transaction as successful
        } finally {
            db.endTransaction(); // End the transaction, committing if successful, rolling back otherwise
        }
        // No need to close db here, as it's often called within a transaction or alongside other db operations.
        // It will be closed in onDestroy of the Activity.
    }


    public List<QuestionItem> getUnansweredQuestions(String username) {
        List<QuestionItem> questionList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        // SQL query to select questions whose IDs are NOT IN the user_answered_questions table for this user
        String SELECT_UNANSWERED_QUERY = "SELECT q." + COLUMN_QUESTION_ID + ", q." + COLUMN_QUESTION + ", " +
                "q." + COLUMN_OPTION1 + ", q." + COLUMN_OPTION2 + ", q." + COLUMN_OPTION3 + ", q." + COLUMN_OPTION4 + ", q." + COLUMN_CORRECT_OPTION +
                " FROM " + TABLE_QUESTIONS + " q " +
                "LEFT JOIN " + TABLE_USER_ANSWERED_QUESTIONS + " uaq " +
                "ON q." + COLUMN_QUESTION_ID + " = uaq." + COLUMN_UAQ_QUESTION_ID + " " +
                "AND uaq." + COLUMN_UAQ_USERNAME + " = ?" + // Filter by current username
                " WHERE uaq." + COLUMN_UAQ_QUESTION_ID + " IS NULL"; // Only select questions not linked to this user

        Cursor cursor = db.rawQuery(SELECT_UNANSWERED_QUERY, new String[]{username});

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUESTION_ID));
                String question = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_QUESTION));
                String option1 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION1));
                String option2 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION2));
                String option3 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION3));
                String option4 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION4));
                int correctOption = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_CORRECT_OPTION));

                questionList.add(new QuestionItem(id, question, option1, option2, option3, option4, correctOption));
            } while (cursor.moveToNext());
        }
        cursor.close();

        return questionList; // Return the list, QuizActivity will handle the fallback if empty
    }


    public int resetAnsweredQuestionsForUser(String username) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete(TABLE_USER_ANSWERED_QUESTIONS,
                COLUMN_UAQ_USERNAME + " = ?",
                new String[]{username});
        // db.close(); // Don't close here if db instance is managed by the activity lifecycle
        return rowsDeleted; // Returns number of rows affected
    }
}