package com.example.splitpay;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class AppRepository {

    //This section is used for DAO declarations
    private UserDAO userDAO;
    private ItemDAO itemDAO;
    private ParticipantDAO participantDAO;
    private BillDAO billDAO;

    private User user;
    private Bill bill;
    private Item item;
    private Participant participant;
    private LiveData<List<User>> allUsers;

    public AppRepository (Application application){
        AppRoomDatabase db = AppRoomDatabase.getDatabase(application);
        userDAO = db.userDAO();
        itemDAO = db.itemDAO();
        participantDAO = db.participantDAO();
        billDAO = db.billDAO();
        allUsers = userDAO.getAllUsers();
    }

    public void insert(User user){
        AppRoomDatabase.databaseWriteExecutor.execute( () -> {
            userDAO.insertUser(user);
        });
    }
    public void update(User user){
        AppRoomDatabase.databaseWriteExecutor.execute( () -> {
            userDAO.updateUser(user);
        });
    }

    public User login(String email, String password) {
        return userDAO.login(email, password);
    }

    public User findUserByEmail(String email) {
        //Callable is a way to pass a block of code as parameter, returning a User as result
        Callable<User> c = () -> {
            return userDAO.getUserByEmail(email);
        };
        //Future represents the result of an asynchronous computation
        Future<User> future = AppRoomDatabase.databaseWriteExecutor.submit(c);
        try {
            //get() will block until the result is ready
            user = future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        return user;
    }

    public User getUserByUserId(int userId){
        Callable<User> callable = () -> userDAO.getUserByUserId(userId);
        Future<User> future = AppRoomDatabase.databaseWriteExecutor.submit(callable);
        try {
            return future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    public int insertBill(Bill bill){
        Callable<Integer> callable = () -> (int) billDAO.insertBill(bill);
        Future<Integer> future = AppRoomDatabase.databaseWriteExecutor.submit(callable);
        try {
            return future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateBill(Bill bill) {
        AppRoomDatabase.databaseWriteExecutor.execute(() -> {
            billDAO.updateBill(bill);
        });
    }

    public Bill findBillByBillId(int billId){
        Callable<Bill> callable = () -> billDAO.getBillById(billId);
        Future<Bill> future = AppRoomDatabase.databaseWriteExecutor.submit(callable);
        try {
            return future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Bill> getBillsByUserId(int userId){
        Callable<List<Bill>> callable = () -> billDAO.getBillsByUserId(userId);
        Future<List<Bill>> future = AppRoomDatabase.databaseWriteExecutor.submit(callable);
        try {
            return future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public int addParticipant(Participant participant) {
        Callable<Integer> callable = () -> (int) participantDAO.insertParticipant(participant);
        Future<Integer> future = AppRoomDatabase.databaseWriteExecutor.submit(callable);
        try {
            return future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Participant> getParticipantsByBillId(int billId){
        Callable<List<Participant>> callable = () -> participantDAO.getParticipantsByBillId(billId);
        Future<List<Participant>> future = AppRoomDatabase.databaseWriteExecutor.submit(callable);
        try {
            return future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateParticipantAmountOwed(int participantId, double amountOwed) {
        AppRoomDatabase.databaseWriteExecutor.execute(() -> {
            participantDAO.updateAmountOwed(participantId, amountOwed);
        });
    }

    public int insertItem(Item item){
        Callable<Integer> callable = () -> (int) itemDAO.insertItem(item);
        Future<Integer> future = AppRoomDatabase.databaseWriteExecutor.submit(callable);
        try {
            return future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Item> getItemsByBillId(int billId){
        Callable<List<Item>> callable = () -> itemDAO.getItemsForBill(billId);
        Future<List<Item>> future = AppRoomDatabase.databaseWriteExecutor.submit(callable);
        try {
            return future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}

