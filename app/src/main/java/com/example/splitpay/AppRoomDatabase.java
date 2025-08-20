package com.example.splitpay;

import static androidx.room.Room.databaseBuilder;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {User.class, Bill.class, Item.class, Participant.class},
        version = 1, exportSchema = false)


@TypeConverters({Converters.class})
public abstract class AppRoomDatabase extends RoomDatabase {

    //Dao's section
    public abstract UserDAO userDAO();
    public abstract ItemDAO itemDAO();
    public abstract ParticipantDAO participantDAO();
    public abstract BillDAO billDAO();

    //The volatile keyword ensures that updates  to a variable are propagated predictably to other threads.
    private static volatile AppRoomDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;

    //This is a fixed thread pool we will use to run database operations asynchronously on a background thread
    //operations such as Insert. Delete, Update
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    //This method is what is called Singleton, this avoid creating more than 1 instance of the Database
    public static AppRoomDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppRoomDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.<AppRoomDatabase>databaseBuilder(context.getApplicationContext(),
                                    AppRoomDatabase.class, "app_database")
                            .addCallback(roomCallback)
                            .fallbackToDestructiveMigration()
                            .build();
                    //This statement is to force the database creation
                    INSTANCE.query("SELECT 1", null);
                }
            }
        }
        return INSTANCE;
    }

    public static Callback roomCallback = new Callback() {
        //OnCreate will be call only the first time the database is created
        //This is a great place to set up initial data in the database.
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db){
            super.onCreate(db);
            populateInitialData(INSTANCE);
            Log.i("XYZ", "onCreate Called");
        }

        //onOpen will be called every time the database is opened
        @Override
        public void onOpen(@NonNull SupportSQLiteDatabase db){
            super.onOpen(db);
            Log.i("XYZ", "onOpen Called");
        }
    };

    private static void populateInitialData(AppRoomDatabase instance){
        AppRoomDatabase.databaseWriteExecutor.execute( ()->{
            UserDAO userDAO = instance.userDAO();
            //Create a new user
            userDAO.insertUser(new User("test123@gmail.com","12345678"));
            //Get the registered user
            User user1 = userDAO.login("test123@gmail.com","12345678");

            BillDAO billDAO = instance.billDAO();
            ParticipantDAO participantDAO = instance.participantDAO();
            ItemDAO itemDAO = instance.itemDAO();
        });
    }
}
