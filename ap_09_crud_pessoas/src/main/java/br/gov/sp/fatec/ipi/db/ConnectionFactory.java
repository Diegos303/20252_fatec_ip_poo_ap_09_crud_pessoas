package br.gov.sp.fatec.ipi.db;

import java.sql.Connection;

public class ConnectionFactory {
  private static String host = "localhost";
  private static String port = "5432";
  private static String user = "postgres";
  private static String password = "postgres";
  private static String database = "poo";

  //20252_fatec_ipi_poo_bossini
  static Connection getConnection() {
    //https://www.google.com:443/search
    String url = String.format(
      "jdbc:postgresql://%s:%s/%s",host,port,database

    );
    return null;



    

  }


  

}
