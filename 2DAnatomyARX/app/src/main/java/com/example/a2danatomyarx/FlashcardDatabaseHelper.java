package com.example.a2danatomyarx;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class FlashcardDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "flashcards.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_FLASHCARDS = "flashcards";
    private static final String COLUMN_FLASHCARD_ID = "id";
    private static final String COLUMN_FLASHCARD_TERM = "term";
    private static final String COLUMN_FLASHCARD_DEFINITION = "definition";
    private static final String COLUMN_FLASHCARD_IS_LEARNED = "is_learned";

    public FlashcardDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_FLASHCARDS_TABLE = "CREATE TABLE " + TABLE_FLASHCARDS + " (" +
                COLUMN_FLASHCARD_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_FLASHCARD_TERM + " TEXT NOT NULL, " +
                COLUMN_FLASHCARD_DEFINITION + " TEXT NOT NULL, " +
                COLUMN_FLASHCARD_IS_LEARNED + " INTEGER DEFAULT 0)";
        db.execSQL(CREATE_FLASHCARDS_TABLE);

        // Insert 15 flashcards
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Femur', 'Thigh bone; longest in body.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Radius', 'Forearm bone on thumb side.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Ulna', 'Forearm bone on pinky side.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Mitochondria', 'Powerhouse of the cell.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Neuron', 'Basic unit of nervous system.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Bicep', 'Muscle that flexes the elbow.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Triceps', 'Muscle that extends the elbow.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Tibia', 'Shinbone; lower leg.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Clavicle', 'Collar bone.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Scapula', 'Shoulder blade.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Patella', 'Kneecap.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Cranium', 'Protects the brain.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Mandible', 'Jaw bone.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Humerus', 'Upper arm bone.')");
        db.execSQL("INSERT INTO flashcards (term, definition) VALUES ('Pelvis', 'Hip bone.')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FLASHCARDS);
        onCreate(db);
    }

    public Cursor getAllFlashcards() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_FLASHCARDS,
                new String[]{COLUMN_FLASHCARD_ID + " AS _id", COLUMN_FLASHCARD_TERM, COLUMN_FLASHCARD_DEFINITION, COLUMN_FLASHCARD_IS_LEARNED},
                null, null, null, null, null);
    }

    public boolean markFlashcardAsLearned(long id, boolean learned) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_FLASHCARD_IS_LEARNED, learned ? 1 : 0);

        int rowsAffected = db.update(TABLE_FLASHCARDS, values, COLUMN_FLASHCARD_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rowsAffected > 0;
    }
}
