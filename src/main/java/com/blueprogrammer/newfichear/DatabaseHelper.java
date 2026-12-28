package com.blueprogrammer.newfichear;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Environment;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.CarModel;
import com.blueprogrammer.pelakyab.model.HistoryKhalafiModel;
import com.blueprogrammer.pelakyab.model.KhalafiModel;
import com.blueprogrammer.pelakyab.model.NomreModel;
import com.blueprogrammer.pelakyab.model.ResponseModel;
import com.blueprogrammer.utils.JavaSource_Calendar;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;


/**
 * Created by ravi on 15/03/18.
 */

public class DatabaseHelper extends SQLiteOpenHelper {

    // Database Version
    private static final int DATABASE_VERSION = 1;
    // Database Name
    private static final String DATABASE_NAME = "Khalafi_App";
    private final Context appContext;
    //private final Context dbContext;

    //private DatabaseHelper mDbHelper;
    public  static String DATABASE_PATH = "";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        appContext = context;
        DATABASE_PATH = appContext.getApplicationInfo().dataDir+"/databases/";
    }
    // Creating Tables
    @Override
    public void onCreate(SQLiteDatabase db) {
        // create notes table
        db.execSQL(KhalafiModel.CREATE_TABLE);
        db.execSQL(HistoryKhalafiModel.CREATE_TABLE);
        db.execSQL(NomreModel.CREATE_TABLE);
        db.execSQL(CarModel.CREATE_TABLE);
    }

    // Upgrading database
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop older table if existed
        //db.execSQL("DROP TABLE IF EXISTS " + KhalafiModel.TABLE_NAME);
        //db.execSQL("DROP TABLE IF EXISTS " + HistoryKhalafiModel.TABLE_NAME);
        //db.execSQL("DROP TABLE IF EXISTS " + NomreModel.TABLE_NAME);
        // Create tables again
        onCreate(db);
    }
    /********** Khalafi Function###############*/
    public long insertKhalafi(List<KhalafiModel> khalafiArray, int ids) {
        // get writable database as we want to write data
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        long id =0;
        for (int i = 0; i < khalafiArray.size(); i++) {
            KhalafiModel khalafi =  khalafiArray.get(i);
            values.put(KhalafiModel.COLUMN_ID_FATHER, ids);
            values.put(KhalafiModel.SHARH_TAKHALOF, khalafi.getSharhTakhalof());
            values.put(KhalafiModel.NOA_TAKHALOF, khalafi.getNoaTakhalof());
            values.put(KhalafiModel.KOD_TAKHALOF, khalafi.getKodeTakhalof());
            values.put(KhalafiModel.MABLAGH_TAKHALOF, khalafi.getMablaghTakhalof());
            values.put(KhalafiModel.MAHALE_TAKHALOF, khalafi.getMahalTakhalof());
            values.put(KhalafiModel.SHAHRE_TAKHALOF, khalafi.getShahrTakhalof());
            values.put(KhalafiModel.TARIKHE_TAKHALOF, khalafi.getTarikhTakhalof());
            values.put(KhalafiModel.SERIAL_TAKHALOF, khalafi.getSerialTakhalof());
            values.put(KhalafiModel.BARCODE_TAKHALOF, khalafi.getBarcodeTakhalof());
            values.put(KhalafiModel.PELAK_TAKHALOF, khalafi.getPelakTakhalof());
            values.put(KhalafiModel.SHOMAREPARDAKHT_TAKHALOF, khalafi.getShPardakhtTakhalof());
            values.put(KhalafiModel.SHOMAREGHABZ_TAKHALOF, khalafi.getShGhabzTakhalof());
            // insert row
            id = db.insert(KhalafiModel.TABLE_NAME, null, values);
        }
        // close db connection
        db.close();
        // return newly inserted row id
        return id;
    }
    public KhalafiModel getKhalafi(int id) {
        // get readable database as we are not inserting anything
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(KhalafiModel.TABLE_NAME,
                null,
                KhalafiModel.COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);
        if (cursor != null)
            cursor.moveToFirst();
        // prepare note object
        KhalafiModel khalafi = new KhalafiModel();
        khalafi.setId(cursor.getInt(cursor.getColumnIndex(KhalafiModel.COLUMN_ID)));
        khalafi.setIdFather(cursor.getInt(cursor.getColumnIndex(KhalafiModel.COLUMN_ID_FATHER)));
        khalafi.setSharhTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.SHARH_TAKHALOF)));
        khalafi.setNoaTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.NOA_TAKHALOF)));
        khalafi.setKodeTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.KOD_TAKHALOF)));
        khalafi.setMablaghTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.MABLAGH_TAKHALOF)));
        khalafi.setMahalTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.MAHALE_TAKHALOF)));
        khalafi.setShahrTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.SHAHRE_TAKHALOF)));
        khalafi.setTarikhTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.TARIKHE_TAKHALOF)));
        khalafi.setSerialTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.SERIAL_TAKHALOF)));
        khalafi.setBarcodeTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.BARCODE_TAKHALOF)));
        khalafi.setPelakTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.PELAK_TAKHALOF)));
        khalafi.setShPardakhtTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.SHOMAREPARDAKHT_TAKHALOF)));
        khalafi.setShGhabzTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.SHOMAREGHABZ_TAKHALOF)));
        // close the db connection
        cursor.close();
        return khalafi;
    }
    public void getreadableDB() {
        // get readable database as we are not inserting anything
        SQLiteDatabase db = this.getReadableDatabase();
    }

    public List<KhalafiModel> getAllKhalafi(int fatherId) {
        List<KhalafiModel> khalafies = new ArrayList<>();
        // Select All Query
        /*String selectQuery = "SELECT  * FROM " + KhalafiModel.TABLE_NAME + " ORDER BY " +
                KhalafiModel.COLUMN_TIMESTAMP + " DESC";*/
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor;
        cursor = db.query(KhalafiModel.TABLE_NAME,
                null,
                KhalafiModel.COLUMN_ID_FATHER + "=?",
                new String[]{String.valueOf(fatherId)}, null, null, null, null);


        // looping through all rows and adding to list
        if (cursor.moveToFirst()) {
            do {
                KhalafiModel khalafi = new KhalafiModel();
                khalafi.setId(cursor.getInt(cursor.getColumnIndex(KhalafiModel.COLUMN_ID)));
                khalafi.setIdFather(cursor.getInt(cursor.getColumnIndex(KhalafiModel.COLUMN_ID_FATHER)));
                khalafi.setSharhTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.SHARH_TAKHALOF)));
                khalafi.setNoaTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.NOA_TAKHALOF)));
                khalafi.setKodeTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.KOD_TAKHALOF)));
                khalafi.setMablaghTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.MABLAGH_TAKHALOF)));
                khalafi.setMahalTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.MAHALE_TAKHALOF)));
                khalafi.setShahrTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.SHAHRE_TAKHALOF)));
                khalafi.setTarikhTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.TARIKHE_TAKHALOF)));
                khalafi.setSerialTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.SERIAL_TAKHALOF)));
                khalafi.setBarcodeTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.BARCODE_TAKHALOF)));
                khalafi.setPelakTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.PELAK_TAKHALOF)));
                khalafi.setShPardakhtTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.SHOMAREPARDAKHT_TAKHALOF)));
                khalafi.setShGhabzTakhalof(cursor.getString(cursor.getColumnIndex(KhalafiModel.SHOMAREGHABZ_TAKHALOF)));
                khalafies.add(khalafi);
            } while (cursor.moveToNext());
        }
        // close db connection
        db.close();
        // return notes list
        return khalafies;
    }

    public int getKhalafiCount() {
        String countQuery = "SELECT  * FROM " + KhalafiModel.TABLE_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(countQuery, null);
        int count = cursor.getCount();
        cursor.close();
        // return count
        return count;
    }
    public int updateKhalafi(KhalafiModel khalafi) {
        /*SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KhalafiModel.COLUMN_NOTE, khalafi.get());
        // updating row
        return db.update(KhalafiModel.TABLE_NAME, values, KhalafiModel.COLUMN_ID + " = ?",
                new String[]{String.valueOf(khalafi.getId())});*/
        return 0;
    }
    public void deleteKhalafi(KhalafiModel khalafi) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(KhalafiModel.TABLE_NAME, KhalafiModel.COLUMN_ID + " = ?",
                new String[]{String.valueOf(khalafi.getId())});
        db.close();
    }

    /**********###### History Khalafi ########*****/
    public long insertHistoryKhalafi(HistoryKhalafiModel hKhalafi, List<KhalafiModel> khalafiArray) {
        // get writable database as we want to write data
        JavaSource_Calendar jb = new JavaSource_Calendar();
        DateFormat dfTime = new SimpleDateFormat("HH:mm");
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(HistoryKhalafiModel.MAJMOE, hKhalafi.getMajmoeGheimat());
        values.put(HistoryKhalafiModel.FATHER_ID, hKhalafi.getFatherId());
        values.put(HistoryKhalafiModel.TEDAD_KOL, hKhalafi.getTedadeKol());
        values.put(HistoryKhalafiModel.TARIKHE_ZAKHIRE,   dfTime.format(Calendar.getInstance().getTime())+" - "+jb.getIranianDate());
        values.put(HistoryKhalafiModel.PELAK, hKhalafi.getPelak());
        values.put(HistoryKhalafiModel.TARIKHE_RAHVAR, hKhalafi.getTarikhUpdateRahvar());
            // insert row
        long id = db.insert(HistoryKhalafiModel.TABLE_NAME, null, values);
        insertKhalafi(khalafiArray, (int) id);
        // close db connection
        db.close();
        // return newly inserted row id
        return id;
    }

    public List<HistoryKhalafiModel> getAllHistory() {
        List<HistoryKhalafiModel> khalafies = new ArrayList<>();
        /*String selectQuery = "SELECT  * FROM " + KhalafiModel.TABLE_NAME + " ORDER BY " +
                KhalafiModel.COLUMN_TIMESTAMP + " DESC";*/
        String selectQuery = "SELECT  * FROM " + HistoryKhalafiModel.TABLE_NAME + " ORDER BY "+ HistoryKhalafiModel.COLUMN_TIMESTAMP + " DESC";
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        // looping through all rows and adding to list
        try {
            if (cursor.moveToFirst()) {
                do {
                    HistoryKhalafiModel hKhalafi = new HistoryKhalafiModel();
                    hKhalafi.setId(cursor.getInt(cursor.getColumnIndex(HistoryKhalafiModel.ID)));
                    hKhalafi.setMajmoeGheimat(cursor.getString(cursor.getColumnIndex(HistoryKhalafiModel.MAJMOE)));
                    hKhalafi.setTedadeKol(cursor.getString(cursor.getColumnIndex(HistoryKhalafiModel.TEDAD_KOL)));
                    hKhalafi.setTarikhZakhire(cursor.getString(cursor.getColumnIndex(HistoryKhalafiModel.TARIKHE_ZAKHIRE)));
                    hKhalafi.setPelak(cursor.getString(cursor.getColumnIndex(HistoryKhalafiModel.PELAK)));
                    hKhalafi.setTarikhUpdateRahvar(cursor.getString(cursor.getColumnIndex(HistoryKhalafiModel.TARIKHE_RAHVAR)));
                    hKhalafi.setFatherId(cursor.getInt(cursor.getColumnIndex(HistoryKhalafiModel.FATHER_ID)));
                    khalafies.add(hKhalafi);
                } while (cursor.moveToNext());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        // close db connection
        db.close();
        // return notes list
        return khalafies;
    }

    public HistoryKhalafiModel getHistory(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(HistoryKhalafiModel.TABLE_NAME,
                null,
                HistoryKhalafiModel.ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);
        if (cursor != null)
            cursor.moveToFirst();

        HistoryKhalafiModel hKhalafi = new HistoryKhalafiModel();
        hKhalafi.setId(cursor.getInt(cursor.getColumnIndex(HistoryKhalafiModel.ID)));
        hKhalafi.setMajmoeGheimat(cursor.getString(cursor.getColumnIndex(HistoryKhalafiModel.MAJMOE)));
        hKhalafi.setTedadeKol(cursor.getString(cursor.getColumnIndex(HistoryKhalafiModel.TEDAD_KOL)));
        hKhalafi.setTarikhZakhire(cursor.getString(cursor.getColumnIndex(HistoryKhalafiModel.TARIKHE_ZAKHIRE)));
        hKhalafi.setPelak(cursor.getString(cursor.getColumnIndex(HistoryKhalafiModel.PELAK)));
        hKhalafi.setTarikhUpdateRahvar(cursor.getString(cursor.getColumnIndex(HistoryKhalafiModel.TARIKHE_RAHVAR)));
        hKhalafi.setFatherId(cursor.getInt(cursor.getColumnIndex(HistoryKhalafiModel.FATHER_ID)));
        // close db connection
        cursor.close();
        // return notes list
        return hKhalafi;
    }
    public void deleteHistory(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int j = db.delete(HistoryKhalafiModel.TABLE_NAME, HistoryKhalafiModel.ID + " = ?",
                new String[]{String.valueOf(id)});
         int i = db.delete(KhalafiModel.TABLE_NAME, KhalafiModel.COLUMN_ID_FATHER + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
    }

    //#### nomre manfi ##############

    public List<NomreModel> getAllNomreManfi() {
        List<NomreModel> nomreha = new ArrayList<>();
        /*String selectQuery = "SELECT  * FROM " + KhalafiModel.TABLE_NAME + " ORDER BY " +
                KhalafiModel.COLUMN_TIMESTAMP + " DESC";*/
        String selectQuery = "SELECT  * FROM " + NomreModel.TABLE_NAME + " ORDER BY "+ NomreModel.COLUMN_TIMESTAMP + " DESC";
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        // looping through all rows and adding to list
        try {
            if (cursor.moveToFirst()) {
                do {
                    NomreModel nomreItem = new NomreModel();
                    nomreItem.setId(cursor.getInt(cursor.getColumnIndex(NomreModel.ID)));
                    nomreItem.setShomareGovahiname(cursor.getString(cursor.getColumnIndex(NomreModel.SHOMARE_GOVAHI)));
                    nomreItem.setTarikhUpdateRahvar(cursor.getString(cursor.getColumnIndex(NomreModel.TARIKHE_RAHVAR)));
                    nomreItem.setTarikhZakhire(cursor.getString(cursor.getColumnIndex(NomreModel.TARIKHE_ZAKHIRE)));
                    nomreItem.setTedadNomreManfi(cursor.getString(cursor.getColumnIndex(NomreModel.TEDAD_NOMRE)));
                    nomreItem.setTedadTakhalof(cursor.getString(cursor.getColumnIndex(NomreModel.TEDAD_TAKHALOF)));
                    nomreItem.setTimestamp(cursor.getString(cursor.getColumnIndex(NomreModel.COLUMN_TIMESTAMP)));
                    nomreha.add(nomreItem);
                } while (cursor.moveToNext());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        // close db connection
        db.close();
        // return notes list
        return nomreha;
    }

    public long insertNomreManfi(NomreModel nModel) {
        // get writable database as we want to write data
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(NomreModel.SHOMARE_GOVAHI, nModel.getShomareGovahiname());
        values.put(NomreModel.TEDAD_NOMRE, nModel.getTedadNomreManfi());
        values.put(NomreModel.TEDAD_TAKHALOF, nModel.getTedadTakhalof());
        values.put(NomreModel.TARIKHE_ZAKHIRE, nModel.getTarikhZakhire());
        values.put(NomreModel.TARIKHE_RAHVAR, nModel.getTarikhUpdateRahvar());
        // insert row
        long id = db.insert(NomreModel.TABLE_NAME, null, values);
        // close db connection
        db.close();
        // return newly inserted row id
        return id;
    }
    public void deleteHistoryNomre(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int j = db.delete(NomreModel.TABLE_NAME, NomreModel.ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
    }

    /****########### CarInput ******/
    public List<CarModel> getAllCars() {
        List<CarModel> listItem = new ArrayList<>();
        String selectQuery = "SELECT  * FROM " + CarModel.TABLE_NAME + " ORDER BY "+ CarModel.COLUMN_TIMESTAMP + " DESC";
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        try {
            if (cursor.moveToFirst()) {
                do {
                    CarModel itemModel = new CarModel();
                    itemModel.setId(cursor.getInt(cursor.getColumnIndex(CarModel.ID)));
                    itemModel.setName(cursor.getString(cursor.getColumnIndex(CarModel.NAME)));
                    itemModel.setPelak(cursor.getString(cursor.getColumnIndex(CarModel.PELAK)));
                    itemModel.setShMotor(cursor.getString(cursor.getColumnIndex(CarModel.SHMOTOR)));
                    itemModel.setShShasi(cursor.getString(cursor.getColumnIndex(CarModel.SHSHASI)));
                    itemModel.setShVin(cursor.getString(cursor.getColumnIndex(CarModel.SHVIN)));
                    itemModel.setShGovahi(cursor.getString(cursor.getColumnIndex(CarModel.SHGOVAHINAME)));
                    itemModel.setShBarcode(cursor.getString(cursor.getColumnIndex(CarModel.SHBARCODE)));
                    itemModel.setShMeli(cursor.getString(cursor.getColumnIndex(CarModel.SHOMAREMELI)));
                    itemModel.setTypeSokht1(cursor.getString(cursor.getColumnIndex(CarModel.TYPESOKHT1)));
                    itemModel.setTypeSokht2(cursor.getString(cursor.getColumnIndex(CarModel.TYPESOKHT2)));
                    itemModel.setZarfiatBak1(cursor.getInt(cursor.getColumnIndex(CarModel.ZARFIATBAK1)));
                    itemModel.setZarfiatBak2(cursor.getInt(cursor.getColumnIndex(CarModel.ZARFIATBAK2)));
                    itemModel.setDoganeSoz(cursor.getInt(cursor.getColumnIndex(CarModel.DOGANESOZ)));
                    itemModel.setShBime(cursor.getString(cursor.getColumnIndex(CarModel.SHBIME)));
                    itemModel.setTozihat(cursor.getString(cursor.getColumnIndex(CarModel.TOZIHAT)));
                    itemModel.setAx(cursor.getString(cursor.getColumnIndex(CarModel.AX)));
                    itemModel.setTimestamp(cursor.getString(cursor.getColumnIndex(CarModel.COLUMN_TIMESTAMP)));

                    listItem.add(itemModel);
                } while (cursor.moveToNext());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        db.close();
        return listItem;
    }
    public long insertCar(CarModel nModel) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
            values.put(CarModel.NAME, nModel.getName());
            values.put(CarModel.PELAK, nModel.getPelak());
            values.put(CarModel.SHMOTOR, nModel.getShMotor());
            values.put(CarModel.SHSHASI, nModel.getShShasi());
            values.put(CarModel.SHVIN, nModel.getShVin());
            values.put(CarModel.SHGOVAHINAME, nModel.getShGovahi());
            values.put(CarModel.SHBARCODE, nModel.getShBarcode());
            values.put(CarModel.SHOMAREMELI, nModel.getShMeli());
            values.put(CarModel.TYPESOKHT1, nModel.getTypeSokht1());
            values.put(CarModel.TYPESOKHT2, nModel.getTypeSokht2());
            values.put(CarModel.ZARFIATBAK1, nModel.getZarfiatBak1());
            values.put(CarModel.ZARFIATBAK2, nModel.getZarfiatBak2());
            values.put(CarModel.DOGANESOZ, nModel.getDoganeSoz());
            values.put(CarModel.SHBIME, nModel.getShBime());
            values.put(CarModel.TOZIHAT, nModel.getTozihat());
            values.put(CarModel.AX, nModel.getAx());
        long id = db.insert(CarModel.TABLE_NAME, null, values);
        db.close();
        return id;
    }
    public void deleteCar(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int j = db.delete(CarModel.TABLE_NAME, CarModel.ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
    }
    public int updateCar(CarModel nModel) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(CarModel.NAME, nModel.getName());
        values.put(CarModel.PELAK, nModel.getPelak());
        values.put(CarModel.SHMOTOR, nModel.getShMotor());
        values.put(CarModel.SHSHASI, nModel.getShShasi());
        values.put(CarModel.SHVIN, nModel.getShVin());
        values.put(CarModel.SHGOVAHINAME, nModel.getShGovahi());
        values.put(CarModel.SHBARCODE, nModel.getShBarcode());
        values.put(CarModel.SHOMAREMELI, nModel.getShMeli());
        values.put(CarModel.TYPESOKHT1, nModel.getTypeSokht1());
        values.put(CarModel.TYPESOKHT2, nModel.getTypeSokht2());
        values.put(CarModel.ZARFIATBAK1, nModel.getZarfiatBak1());
        values.put(CarModel.ZARFIATBAK2, nModel.getZarfiatBak2());
        values.put(CarModel.DOGANESOZ, nModel.getDoganeSoz());
        values.put(CarModel.SHBIME, nModel.getShBime());
        values.put(CarModel.TOZIHAT, nModel.getTozihat());
        values.put(CarModel.AX, nModel.getAx());
        // updating row
        return db.update(CarModel.TABLE_NAME, values, CarModel.ID + " = ?",
                new String[]{String.valueOf(nModel.getId())});
    }




    public ResponseModel importDB(Context cntx) {
        ResponseModel s = new ResponseModel();
        boolean operqation = false;

        try {
            File sd = new File(cntx.getExternalFilesDir(null).getAbsolutePath());
            //File data = mContxt.getDatabasePath(DATABASE_NAME);
            if (sd.canWrite()) {

                String backupDBPath = "/PelakYab/pelakbackup"; // From SD directory.
                File programDb = new File(DATABASE_PATH+DATABASE_NAME);
                File backupDB = new File(sd, backupDBPath);
                if(!backupDB.exists()) {
                    s.setStutus(true);
                    s.setResponse(cntx.getString(R.string.notbackupyet));
                    return s;
                }

                FileChannel inChannel = new FileInputStream(backupDB).getChannel();
                FileChannel outChannel = new FileOutputStream(programDb).getChannel();
                inChannel.transferTo(0, inChannel.size(), outChannel);
                inChannel.close();
                outChannel.close();
                s.setStutus(true);
                s.setResponse(cntx.getString(R.string.restorysucced));

            }
        } catch (Exception e) {
            s.setStutus(false);
            s.setResponse(cntx.getString(R.string.erroronrestore));
            e.printStackTrace();

        }
        return  s;
    }

    public  ResponseModel exportDB(Context cntx) {

        ResponseModel s = new ResponseModel();
        try {
            File sd = new File(cntx.getExternalFilesDir(null).getAbsolutePath());
            //File data = mContxt.getDatabasePath(DatabaseHandlerInput.DATABASE_NAME);


            if (sd.canWrite()) {
                //String currentDBPath = DATABASE_PATH2;
                String backupDBPath = "/PelakYab/pelakbackup";

                File currentDB =  new File(DATABASE_PATH+DATABASE_NAME);
                File backupDB = new File(sd, backupDBPath);
                if (!backupDB.getParentFile().exists())
                    backupDB.getParentFile().mkdirs();

                if (!backupDB.exists()) {
                    backupDB.createNewFile();
                }

                FileChannel src = new FileInputStream(currentDB).getChannel();
                FileChannel dst = new FileOutputStream(backupDB).getChannel();

                dst.transferFrom(src, 0, src.size());
                src.close();
                dst.close();
                s.setStutus(true);
                s.setResponse(cntx.getString(R.string.backupsucced));
            }
        } catch (Exception e) {
            s.setStutus(false);
            s.setResponse(cntx.getString(R.string.backuperror));
        }
        return  s;
    }

}