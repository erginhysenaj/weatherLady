package dao;

// nje klase dao (data access object) sherben per te percaktuar
// cfare te dhenash duam te dergojme dhe cfare te dhenash duam te marim

import entity.WeatherData;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.List;

public class WeatherDAO {


    //metoda per te ruajtur nje objekt te tipit Weatherdata ne databaze
    public void saveWeatherData(WeatherData weatherData){
        Session session= HibernateUtil.getSession();

        // nje transaction eshte nje grup operacionesh qe duhen te
        //perfundojn te gjitha me sukses ose te mos behen fare. Nese ndodh nje problem
        //gjate transaksionit atehere duhet te anullohet transaksioni
        //siguron konistence dhe integritetin e te dhenave

        Transaction transaction=session.beginTransaction();
        session.persist(weatherData); //ruan objetin weatherData ne databaze
                                      // krijon nje rresht te ri ne tabele

        transaction.commit(); //eshte nje hap i rendesishem sepse siguron qe ndryshimet e bera
        //jane ruajtur ne databaze

    }
    //metode  qe merr te dhenat e motit per nje qytet te dhen
    public List<WeatherData> getWeatherDataByLocation(String city , String country){
        Session session= HibernateUtil.getSession();
        Transaction transaction= session.beginTransaction();

        //query per te marr te dhenat e motit per qytetin dhe vendin
        // qe kemi vendos. Kjo metode ekzektuton nje HQL(Hibernate Query Language)
        String hql="From WeatherData wd WHERE wd.location.city =: city AND wd.location.country";
        // krijo nje query qe eshte e bazuar ne hql dhe ekzekuton ne entitetin WeatherData
        Query<WeatherData> query= session.createQuery(hql, WeatherData.class);
        query.setParameter("city", city);
        query.setParameter("country",country);

        List<WeatherData> weatherDataList=query.list(); //kthimi ne list te dhenave
        transaction.commit();

        return weatherDataList;

    }
}
