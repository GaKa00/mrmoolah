package com.mrmoolah.service;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mrmoolah.common.AuditLog;
import com.mrmoolah.common.BankAccount;
import com.mrmoolah.common.Transaction;
import com.mrmoolah.common.User;
import com.mrmoolah.hooks.getCollection;
import com.mrmoolah.security.JwtGuard;
import com.mrmoolah.transaction.TransactionFn;
import org.bson.Document;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class AdminService {

    static MongoCollection<Document> accounts = getCollection.manager("accounts");
    static MongoCollection<Document> users = getCollection.manager("users");
    static MongoCollection<Document> transactions = getCollection.manager("transactions");
    static MongoCollection<Document> audits = getCollection.manager("auditLogs");


    private static boolean checkAdmin(String token) {
        if (!JwtGuard.isAdmin(token)) {
            System.out.println("Access denied. Admins only.");
            return false;
        }
        return true;
    }

    public static List<User> listAllUsers(String token) {
        if (!checkAdmin(token)) return null;
    List<User> allUsers = new ArrayList<>();

    for (Document doc : users.find()) {
        User user = new User(
                doc.getObjectId("_id").toHexString(),
                doc.getString("username"),
                doc.getString("email"),
                doc.getString("role")
        );
        allUsers.add(user);
    }
        return allUsers;




    }

    public static List<BankAccount> listAllAccounts(String token) {
        if (!checkAdmin(token)) return null;

        List<BankAccount> allAccounts = new ArrayList<>();

        for (Document doc : accounts.find()) {
            BankAccount account = new BankAccount(
                    doc.getObjectId("_id").toHexString(),
                    doc.getString("name"),
                    doc.getString("userId"),
                    doc.getString("accountNumber"),
                    doc.getString("type"),
                    new BigDecimal(doc.get("balance").toString()),
                    doc.getString("currency")


            );
            allAccounts.add(account);
        }
        return allAccounts;


    }

    public static List<AuditLog> getUserActivity(String token, String id) {
        if (!checkAdmin(token)) return null;

        List<AuditLog> userActivity = new ArrayList<>();
        FindIterable<Document> logs = audits.find(Filters.eq("userId", id));

        for (Document doc : logs) {
            AuditLog log = new AuditLog(
                    doc.getString("userId"),
                    doc.getString("action"),
                    doc.getString("details"),
                    doc.getDate("timestamp")
            );
            userActivity.add(log);
        }
            return userActivity;

    }

    public static void manufactureTransaction(String token ,Transaction transaction) {
        if (!checkAdmin(token)) return ;



    }

    public static void blockAccountAccess(String token , String accountNumber ) {
        if (!checkAdmin(token)) return ;

        Document accDoc = accounts.find(Filters.eq("accountNumber", accountNumber)).first();

        if (accDoc == null) {
            System.out.println("Account not found.");
            return;
        }
        accounts.updateOne(
                Filters.eq("accountNumber", accountNumber),
                Updates.set("status", "BLOCKED")
        );



    }


}
