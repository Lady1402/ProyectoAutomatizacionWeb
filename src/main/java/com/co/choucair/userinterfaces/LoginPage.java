package com.co.choucair.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

  public static final Target TXT_USER = Target.the("Textbox usuario")
         .located(By.xpath("/html/body/div[1]/div/div[2]/div[1]/div/div/form/div[1]/input"));
  public static final Target TXT_PASS = Target.the("Textbox password")
          .located(By.xpath("/html/body/div[1]/div/div[2]/div[1]/div/div/form/div[2]/input"));
  public static final Target BTN_SUBMIT = Target.the("Boton Login")
          .located(By.xpath("/html/body/div[1]/div/div[2]/div[1]/div/div/form/input"));

  public static final Target BTN_ADD_TO_CAR = Target.the("Boton seleccionar producto")
          .located(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div/div[2]/div[2]/div[2]/button"));
  public static final Target BTN_CAR = Target.the("Boton seleccionar producto")
          .located(By.xpath("/html/body/div[1]/div/div/div[1]/div[1]/div[3]/a"));
  public static final Target BTN_CHECKOUT = Target.the("Boton seleccionar producto")
          .located(By.xpath("/html/body/div[1]/div/div/div[2]/div/div[2]/button[2]"));
  public static final Target TEXTBOXFIRSTNAME = Target.the("texbox nombre")
          .located(By.xpath("/html/body/div[1]/div/div/div[2]/div/form/div[1]/div[1]/input"));
  public static final Target TEXTBOXLASTNAME = Target.the("texbox apellido")
          .located(By.xpath("//html/body/div[1]/div/div/div[2]/div/form/div[1]/div[2]/input"));
  public static final Target TEXTBOXPOSTALCODE = Target.the("texbox codigo postal")
          .located(By.xpath("/html/body/div[1]/div/div/div[2]/div/form/div[1]/div[3]/input"));
  public static final Target BTN_CONTINUE = Target.the("Boton continuar")
          .located(By.xpath("/html/body/div[1]/div/div/div[2]/div/form/div[2]/input"));
  public static final Target BTN_FINISSH = Target.the("Boton finalizar")
          .located(By.xpath("/html/body/div[1]/div/div/div[2]/div/div[2]/div[9]/button[2]"));
  public static final Target BTN_BACK_HOME = Target.the("Boton finalizar")
          .located(By.xpath("/html/body/div[1]/div/div/div[2]/button"));

public static final Target BTN_CANCEL = Target.the("Boton cancelar")
        .located(By.xpath("/html/body/div[1]/div/div/div[2]/div/form/div[2]/button"));
  public static final Target BTN_CONTINUE_SHOPPING = Target.the("Boton continuar comprando")
          .located(By.xpath("/html/body/div[1]/div/div/div[2]/div/div[2]/button[1]"));
  public static final Target BTN_ADD_TO_CAR_OTRO = Target.the("Boton seleccionar producto")
          .located(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div/div[5]/div[2]/div[2]/button"));

  public static final Target DROPLIST_LOGOUT = Target.the("lista desplegable logout")
          .located(By.xpath("/html/body/div[1]/div/div/div[1]/div[1]/div[1]/div/div[1]/div/button"));
  public static final Target BTN_LOGOUT = Target.the("Boton logout")
          .located(By.xpath("/html/body/div[1]/div/div/div[1]/div[1]/div[1]/div/div[2]/div[1]/nav/a[3]"));

  /*
  public static final Target LABELADMIN = Target.the("Label Admin")
          .located(By.xpath("(//*[contains(@class,'oxd-main-menu-item-wrapper')])[1]"));
  public static final Target TEXTBOXUSERNAME = Target.the("texbox buscar username")
          .located(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/input"));
  public static final Target BTN_SEARCH = Target.the("Boton buscar username")
          .located(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]"));


  public static final Target LABELPIM = Target.the("Label pim")
          .located(By.xpath("(//*[contains(@class,'oxd-main-menu-item-wrapper')])[2]"));
  public static final Target NAVBAR_ADDEMPLOYEE = Target.the("barra agregar empleado")
          .located(By.xpath(" (//*[contains(@class,'oxd-topbar-body-nav-tab')])[5]"));
  public static final Target FIRST_EMPLOYEE = Target.the("first name agregar empleado")
          .located(By.xpath("(//*[contains(@class,'oxd-input oxd-input--active orangehrm-firstname')])[1]"));
  public static final Target MIDDLE_EMPLOYEE = Target.the("middlename agregar empleado")
          .located(By.xpath("(//*[contains(@class,'oxd-input oxd-input--active orangehrm-middlename')])[1]"));
  public static final Target LAST_EMPLOYEE = Target.the("lastname agregar empleado")
          .located(By.xpath("(//*[contains(@class,'oxd-input oxd-input--active orangehrm-lastname')])[1]"));
  public static final Target SAVE_EMPLOYEE = Target.the("Boton grabar empleado")
          .located(By.xpath("(//button)[5]"));

  public static final Target LABELRECRUITMENT = Target.the("Label recruitment")
          .located(By.xpath("/html/body/div[1]/div[1]/div[1]/aside/nav/div[2]/ul/li[5]/a/span"));
  public static final Target DROPLIST_VACANCY = Target.the("lista desplegable Titulo")
         .located(By.xpath("(//*[contains(@class,'oxd-select-text-input')])[2]"));
  public static final Target BTN_SEARCH_CANDIDATO = Target.the("Boton buscar")
          .located(By.xpath("/html/body/div[1]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[4]/button[2]"));
  public static final Target SELECT_VACANCY = Target.the("lista desplegable Titulo")
          .located(By.xpath("//*[contains(text(),'Senior QA Lead')]"));

  public static final Target EMPLOYEE_NAME = Target.the("textbox nombre empleado")
          .located(By.xpath("(//input)[2]"));
  public static final Target EMPLOYEE_ID = Target.the("textbox ID empleado")
          .located(By.xpath("(//input)[3]"));
  public static final Target DROPLIST_EMPLOYMENT_STATUS = Target.the("droplist Status")
          .located(By.xpath("(//*[contains(@class,'oxd-select-wrapper')])[1]"));
  public static final Target SELECT_STATUS = Target.the("seleccionar status de droplist Status")
          .located(By.xpath("(//*[contains(@class,'oxd-select-option')])[2]"));
  public static final Target DROPLIST_INCLUDE_STATUS = Target.the("droplist include")
          .located(By.xpath("(//*[contains(@class,'oxd-select-wrapper')])[2]"));
  public static final Target SUPERVISOR_NAME = Target.the("textbox nombre supervisor")
          .located(By.xpath("(//input)[4]"));
*/
}