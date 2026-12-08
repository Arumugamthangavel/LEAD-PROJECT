/*===========================================================================+
 |   Copyright (c) 2001, 2005 Oracle Corporation, Redwood Shores, CA, USA    |
 |                         All rights reserved.                              |
 +===========================================================================+
 |  HISTORY                                                                  |
 +===========================================================================*/
package xxitscust.oracle.apps.xxitscust.invoice.webui;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;

import java.sql.ResultSet;

import java.sql.SQLException;

import java.sql.Types;

import oracle.apps.fnd.common.VersionInfo;
import oracle.apps.fnd.framework.OAException;
import oracle.apps.fnd.framework.OAViewObject;
import oracle.apps.fnd.framework.webui.OAControllerImpl;
import oracle.apps.fnd.framework.webui.OAPageContext;
import oracle.apps.fnd.framework.webui.OAWebBeanConstants;
import oracle.apps.fnd.framework.webui.beans.OAWebBean;

import oracle.apps.fnd.framework.webui.beans.layout.OAHeaderBean;

import oracle.jbo.Row;

//extra
import oracle.jbo.RowSetIterator;
import oracle.jbo.server.RowImpl;
//...


import xxitscust.oracle.apps.xxitscust.invoice.server.InvoiceAMImpl;
import xxitscust.oracle.apps.xxitscust.invoice.server.InvoiceEVOImpl;


/**
 * Controller for ...
 */

 public class SearchCO extends OAControllerImpl
 {
     public static final String RCS_ID="$Header$";
     public static final boolean RCS_ID_RECORDED =
         VersionInfo.recordClassVersion(RCS_ID, "%packagename%");

     /**
      * Layout and page setup logic for a region.
      */
     public void processRequest(OAPageContext pageContext, OAWebBean webBean)
     {
         super.processRequest(pageContext, webBean);

         writeLog(pageContext, "Inside PR of Search page", 4);

         InvoiceAMImpl invAM = (InvoiceAMImpl)pageContext.getApplicationModule(webBean);

         OAViewObject hVO = invAM.getHeaderVO();
         OAViewObject lVO = invAM.getLineVO();

         hVO.setWhereClause("1=1");         //headerVO
         hVO.executeQuery();

         lVO.setWhereClause("1=1");         //lineVO
         lVO.executeQuery();
         
         String event = null;
         
         try 
         {
             event = pageContext.getParameter(EVENT_PARAM);
         }
         catch (Exception e) 
         {
             writeLog(pageContext,"Can't get the event" + e, 4);
         }
        
        
        if("save".equals(event))
         {
            throw new OAException("DATA Saved SUCCESSFULLY", OAException.INFORMATION);
         }
         if("submitted".equals(event))
          {
             throw new OAException("DATA Submitted SUCCESSFULLY", OAException.INFORMATION);
          }       
        if("cancel".equals(event))
         {
         
            throw new OAException("Don't Worry. We didn't take your DATA into table", OAException.INFORMATION);
         }  
         if("refreshcancel".equals(event))
          {
          
             throw new OAException("Feeling Refreshed enough?", OAException.INFORMATION);
          }
//        if("LineSave".equals(event))
//         {
//         
//            throw new OAException("DATA Saved SUCCESSFULLY", OAException.INFORMATION);
//         }        
        if("delete".equals(event))
         {
         
            throw new OAException("DATA deleted", OAException.CONFIRMATION);
         }

         writeLog(pageContext, "Inside PR. came across", 4);
         
         
//Prepared Statement
       PreparedStatement welcomeUser = null;
       ResultSet rs = null;

       try
       {
           String sqlStatement =
               "select user_name " +
               "from fnd_user " +
               "where user_id = ?";

           welcomeUser = invAM.getOADBTransaction().createPreparedStatement(sqlStatement, 1); ///preparing the PS to perform the transaction with Db
           
           writeLog(pageContext,"User Id ---> " + pageContext.getUserId(), 4); //After prepare.We getting the user ID with "getUserId()"

           welcomeUser.setInt(1, pageContext.getUserId()); //set it up againts welcomeUser
           //Assigns the logged-in user ID to the first '1'= place userId = actual value SQL placeholder

           rs = welcomeUser.executeQuery(); //transfer the UserId and SQL query to DB to Execute

           if (rs.next()) //Checking if the Excution worked
           {
                writeLog(pageContext,"Row Exist, So stored it in next row of Result Set", 4);
               
               String userName = rs.getString("user_name"); //Store the getted User_name in userName

               if (userName != null && !userName.equals(""))
               {
                   OAHeaderBean welcomeRegion = (OAHeaderBean)webBean.findChildRecursive("WelcomeRN"); //Web Beans is an application class in Java that holds business logic and can be called directly from Java code or through Unified Expression Language (EL)
                   //above finally which Region is to be used to ddisplay gotten UserID
                   //webBean: Represents the OAF page's web bean hierarchy.
                   // findChildRecursive(): Searches for a child component inside the page hierarchy.
                   // "WelcomeRN": The ID of the component being searched for.
                   // OAHeaderBean: The OAF bean class used for the header.
                   
                   
                   writeLog(pageContext,"User name ---> " + welcomeRegion, 4);
                   
                   if (welcomeRegion != null)
                   {
                       welcomeRegion.setText("Welcome " + userName);
                       
                   }
               }
           }
       }
       catch (Exception e)
       {
           writeLog(pageContext,"can't execute the USER ID Mission.(Failed) " +e , 4);
           e.printStackTrace();
       }
       finally
       {
           try
           {
               if (rs != null)
                   rs.close();

               if (welcomeUser != null)
                   welcomeUser.close();
           }
           catch (Exception e)
           {
               e.printStackTrace(); //this exception give the error log with path of where it is coming from
           }
       }
                    
        // End of Prepared Statement
         
         
     }
     


     /**
      * Procedure to handle form submissions.
      */

      public void processFormRequest(OAPageContext pageContext, OAWebBean webBean)
      {
          super.processFormRequest(pageContext, webBean);

          writeLog(pageContext, "Inside PFR of Search page", 4);

          InvoiceAMImpl invAM = (InvoiceAMImpl)pageContext.getApplicationModule(webBean);

          OAViewObject hVO      = invAM.getHeaderVO();
          OAViewObject lVO      = invAM.getLineVO();
          OAViewObject cvo      = invAM.getHeaderEVO();
          OAViewObject lsVO     = invAM.getLineEVO();
           
          
          String event = pageContext.getParameter(EVENT_PARAM);

          writeLog(pageContext, "Event Name --> " + event, 4);                                                 //Web Beans is an application class in Java that holds business logic and can be called directly from Java code or through Unified Expression Language (EL)
          writeLog(pageContext, "ROW REFERENCE --> " + pageContext.getParameter( OAWebBeanConstants.EVENT_SOURCE_ROW_REFERENCE), 4);



          // HEADER SEARCH EVENT
          if("searchHeader".equals(event))
          {
              writeLog(pageContext, "INSIDE HEADER SEARCH", 4);

              String invoiceNum = null;
              String vendorName = null;
              String vendorSite = null;
              String invoiceDate = null;
              String invoiceAmount = null;
              String invoiceType = null;
              String invoiceCurrencyCode = null;
              String fromDate = null;
              String toDate = null;


              // parameter from items

              try
              {
                  invoiceNum = pageContext.getParameter("InvoiceNumberIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Invoice Number Exception --> " + e, 4);
              }

              try
              {
                  vendorName = pageContext.getParameter("VendorNameIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Vendor Name Exception --> " + e, 4);
              }

              try
              {
                  vendorSite = pageContext.getParameter("VendorSiteIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Vendor Site Exception --> " + e, 4);
              }

              try
              {
                  invoiceDate = pageContext.getParameter("InvoiceDateIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Invoice Date Exception --> " + e, 4);
              }

              try
              {
                  invoiceAmount = pageContext.getParameter("InvoiceAmountIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Invoice Amount Exception --> " + e, 4);
              }

              try
              {
                  invoiceType = pageContext.getParameter("InvoiceTypeIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Invoice Type Exception --> " + e, 4);
              }

              try
              {
                  invoiceCurrencyCode = pageContext.getParameter("InvoiceCurCodeIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Invoice Currency Exception --> " + e, 4);
              }

              try
              {
                  fromDate = pageContext.getParameter("FromDateIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "From Date Exception --> " + e, 4);
              }

              try
              {
                  toDate = pageContext.getParameter("ToDateIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "To Date Exception --> " + e, 4);
              }
              
              writeLog(pageContext, "Vendor name from user ---> " + vendorName, 4);


                //Callable statement
                

                 //Callable statement
                
              //where class for header invoice table

              String whereClause = "1=1";
                
                
                
              if(invoiceNum != null && !invoiceNum.equals(""))
              {
                  whereClause = whereClause + " and invoice_num = '" + invoiceNum + "'";
              }

              if(vendorName != null && !vendorName.equals(""))
              {
                  whereClause = whereClause + " and vendor_name = '" + vendorName + "'";
              }

              if(vendorSite != null && !vendorSite.equals(""))
              {
                  whereClause = whereClause + " and vendor_site = '" + vendorSite + "'";
              }

              if(invoiceAmount != null && !invoiceAmount.equals(""))
              {
                  whereClause = whereClause + " and invoice_amount = " + invoiceAmount;
              }

              if(invoiceType != null && !invoiceType.equals(""))
              {
                  whereClause = whereClause +  " and invoice_type_lookup_code = '" + invoiceType + "'";
              }

              if(invoiceCurrencyCode != null && !invoiceCurrencyCode.equals(""))
              {
                  whereClause = whereClause +  " and invoice_currency_code = '" + invoiceCurrencyCode + "'";
              }

              if(invoiceDate != null && !invoiceDate.equals(""))
              {
                  whereClause = whereClause +   " and invoice_date >= TO_DATE('" + invoiceDate + "','DD-Mon-YYYY')" +
                                                " and invoice_date < TO_DATE('" + invoiceDate + "','DD-Mon-YYYY') + 1";
              }

              if(fromDate != null && !fromDate.equals("") &&
                 toDate != null && !toDate.equals(""))
              {
                  whereClause = whereClause +   " and invoice_date >= TO_DATE('" + fromDate + "','DD-Mon-YYYY')" +
                                                " and invoice_date < TO_DATE('" + toDate + "','DD-Mon-YYYY') + 1";
              }
              else if(fromDate != null && !fromDate.equals(""))
              {
                  whereClause = whereClause + " and invoice_date >= TO_DATE('" + fromDate + "','DD-MON-YYYY')";
              }
              else if(toDate != null && !toDate.equals(""))
              {
                  whereClause = whereClause + " and invoice_date < TO_DATE('" + toDate + "','DD-MON-YYYY') + 1";
              }


              //header table execute

              writeLog(pageContext, "HEADER WHERE CLAUSE --> " + whereClause, 4);

              hVO.setWhereClause(whereClause);
              hVO.executeQuery();

              writeLog(pageContext, "HEADER SEARCH COMPLETED", 4);
          }


          // LINE STAGING SEARCH EVENT


          if("searchLine".equals(event))
          {
              writeLog(pageContext, "INSIDE LINE STAGING SEARCH", 4);
              
              String lineNumber = null;
              String lineType = null;
              String description = null;
              String glDate = null;
              String lineFromDate = null;
              String lineToDate = null;
              String lineAmount = null;


              //line try catch area

              try
              {
                  lineNumber = pageContext.getParameter("LINE_NUMBER_IT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Line Number Exception --> " + e, 4);
              }

              try
              {
                  lineType = pageContext.getParameter("LINE_TYPE_LOOKUP_CODE_IT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Line Type Exception --> " + e, 4);
              }

              try
              {
                  description = pageContext.getParameter("DESCRIPTIONIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Description Exception --> " + e, 4);
              }

              try
              {
                  glDate = pageContext.getParameter("GL_DATE_IT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "GL Date Exception --> " + e, 4);
              }

              try
              {
                  lineFromDate = pageContext.getParameter("LINE_FROM_DATE_IT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Line From Date Exception --> " + e, 4);
              }

              try
              {
                  lineToDate = pageContext.getParameter("LINE_TO_DATE_IT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Line To Date Exception --> " + e, 4);
              }

              try
              {
                  lineAmount = pageContext.getParameter("AMOUNT_IT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Line Amount Exception --> " + e, 4);
              }


              // Build Line Where Clause

              String WhereClause = "1=1";

              if(lineNumber != null && !lineNumber.equals(""))
              {
                  WhereClause = WhereClause + " and line_number = " + lineNumber;
              }

              if(lineType != null && !lineType.equals(""))
              {
                  WhereClause = WhereClause + " and line_type_lookup_code = '" + lineType + "'";
              }

              if(description != null && !description.equals(""))
              {
                  WhereClause = WhereClause + " and description = '" + description + "'";
              }

              if(lineAmount != null && !lineAmount.equals(""))
              {
                  WhereClause = WhereClause + " and amount = " + lineAmount;
              }

              if(glDate != null && !glDate.equals(""))
              {
                  WhereClause = WhereClause +   " and gl_date >= TO_DATE('" + glDate + "','DD-Mon-YYYY')" +
                                                        " and gl_date < TO_DATE('" + glDate + "','DD-Mon-YYYY') + 1";
              }

              if(lineFromDate != null && !lineFromDate.equals("") && lineToDate != null && !lineToDate.equals(""))
              {
                  WhereClause = WhereClause +   " and gl_date >= TO_DATE('" + lineFromDate + "','DD-Mon-YYYY')" +
                                                        " and gl_date < TO_DATE('" + lineToDate + "','DD-Mon-YYYY') + 1";
              }
              else if(lineFromDate != null && !lineFromDate.equals(""))
              {
                  WhereClause = WhereClause + " and gl_date >= TO_DATE('" + lineFromDate + "','DD-Mon-YYYY')";
              }
              else if(lineToDate != null && !lineToDate.equals(""))
              {
                  WhereClause = WhereClause + " and gl_date < TO_DATE('" + lineToDate + "','DD-Mon-YYYY') + 1";
              }

              // Execute Line Search

              writeLog(pageContext, "LINE WHERE CLAUSE --> " + WhereClause, 4);

              lVO.setWhereClause(WhereClause);
              lVO.executeQuery();

              writeLog(pageContext, "LINE SEARCH COMPLETED", 4);
          }


          // CREATE EVENT FOR Header

          if("create".equals(event))
          {
              writeLog(pageContext, "Inside Create Event", 4);

              pageContext.setForwardURL
              (
                  "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/CreatePG",
                  null,
                  OAWebBeanConstants.KEEP_MENU_CONTEXT,  //Web Beans is an application class in Java that holds business logic and can be called directly from Java code or through Unified Expression Language (EL)
                  null,
                  null,
                  false,
                  OAWebBeanConstants.ADD_BREAD_CRUMB_YES,
                  OAWebBeanConstants.IGNORE_MESSAGES
              );
          }
          

          // CREATE EVENT FOR Line

          if("linecreate".equals(event))
          {
              writeLog(pageContext, "Inside Create Event", 4);

              pageContext.setForwardURL
              (
                  "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/CreatePG",
                  null,
                  OAWebBeanConstants.KEEP_MENU_CONTEXT,   //Web Beans is an application class in Java that holds business logic and can be called directly from Java code or through Unified Expression Language (EL)
                  null,
                  null,
                  false,
                  OAWebBeanConstants.ADD_BREAD_CRUMB_YES,
                  OAWebBeanConstants.IGNORE_MESSAGES
              );
          }




          // CANCEL EVENT for both header and line

           if ("refreshcancel".equals(event))
           {
               writeLog(pageContext, "Inside Cancel Event", 4);
               
               lVO.setWhereClause("1=1");  // Reset Line VO query
               lVO.executeQuery();

               writeLog(pageContext, "Search fields cleared successfully", 4);

               pageContext.forwardImmediatelyToCurrentPage(
                   null,
                   false,
                   null
               );
           }
          

          // UPDATE

           if("update".equals(event))
           {
               writeLog(pageContext, "Inside Update event of Header", 4);

               // getting invoice status
               String status = pageContext.getParameter("p_status");
               writeLog(pageContext, "Invoice Status ---> " + status, 4);
               

               // Check whether invoice is submitted
               if("Submitted".equals(status))
               {
                   throw new OAException("Submitted invoice cannot be updated.",OAException.WARNING);
               }

               pageContext.setForwardURL(
                   "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/CreatePG",
                   null,
                   OAWebBeanConstants.KEEP_MENU_CONTEXT,
                   null,
                   null,
                   false,
                   OAWebBeanConstants.ADD_BREAD_CRUMB_YES,
                   OAWebBeanConstants.IGNORE_MESSAGES
               );
           }

          if("lnupdate".equals(event))
          {
              writeLog(pageContext, "Inside Update event of line", 4);               // Continue existing update navigation to create page

              pageContext.setForwardURL(
                  "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/CreatePG",
                  null,
                  OAWebBeanConstants.KEEP_MENU_CONTEXT,
                  null,
                  null,
                  false,
                  OAWebBeanConstants.ADD_BREAD_CRUMB_YES,
                  OAWebBeanConstants.IGNORE_MESSAGES
              );
          }


              
              
              //delete for header
//              
//      if("delete".equals(event))
//      {
//          writeLog(pageContext, "Inside Delete ", 4);
//          
//          Row invRow   = cvo.getCurrentRow();
//          invRow.remove();
//      
//          writeLog(pageContext, "invRow ---> " + invRow, 4);
//      
//
//          invAM.getOADBTransaction().commit();
//          writeLog(pageContext, "Inside Delete event", 4);
//          String            rowREF  = pageContext.getParameter(OAWebBeanConstants.EVENT_SOURCE_ROW_REFERENCE);
//          InvoiceEVOImpl    rowAM   = (InvoiceEVOImpl)invAM.findRowByRef(rowREF);
//          rowAM.remove();
//          invAM.getOADBTransaction().commit();
//          writeLog(pageContext, "delete got commit", 4);

//          pageContext.setForwardURL (
//                                    
//                                    "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/CreatePG"   ,
//                                     null                                                                   ,
//                                     OAWebBeanConstants.KEEP_MENU_CONTEXT                                   ,
//                                     null                                                                   ,
//                                     null                                                                   ,
//                                     false                                                                  ,
//                                     OAWebBeanConstants.ADD_BREAD_CRUMB_YES                                 ,
//                                     OAWebBeanConstants.IGNORE_MESSAGES
//                                    );
//      }
                      
             if ("lndelete".equals(event))
             {
                
                 // Continue existing delete navigation to create page
                 pageContext.setForwardURL(
                     "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/CreatePG",
                     null,
                     OAWebBeanConstants.KEEP_MENU_CONTEXT,
                     null,
                     null,
                     false,
                     OAWebBeanConstants.ADD_BREAD_CRUMB_YES,
                     OAWebBeanConstants.IGNORE_MESSAGES
                 );
            }

             
                      
            //(Select Flag Deletion) Still in Progress
          if ("alldelete".equals(event))
          {
              writeLog(pageContext, "Inside Select Flag Delete", 4);

              Row[] selectedRows = hVO.getFilteredRows("SelectFlag", "Y");

              writeLog(pageContext,"Selected Invoice Count --> " + selectedRows.length, 4);

              if (selectedRows.length == 0)
              {
                  throw new OAException("Please select at least one invoice to delete.",OAException.WARNING);
              }

              PreparedStatement deleteLinePS = null;
              PreparedStatement deleteHeaderPS = null;

              try
              {
                  String deleteLineSQL = "delete from xxits_ims_inv_line_t_t where invoice_id = ?";
                  String deleteHeaderSQL = "delete from xxits_ims_inv_header_t_t where invoice_id = ?";

                  deleteLinePS = invAM.getOADBTransaction().createPreparedStatement( deleteLineSQL, 1);
                  deleteHeaderPS = invAM.getOADBTransaction().createPreparedStatement(deleteHeaderSQL, 1);

                  for (int i = 0; selectedRows.length > i; i++)
                  {
                      String invIdFordele = null;
                      
                      try
                      {
                      invIdFordele = selectedRows[i].getAttribute("InvoiceId").toString();
                      //employeeNumber = rows[i].getAttribute("EmployeeNumber").toString();
                      }
                      catch(Exception e)
                      {
                                     writeLog(pageContext,"Invoice is null or can't retrived " + e, 4);
                                     invAM.getOADBTransaction().rollback();
                      }
                      
                      if (invIdFordele == null)
                      {
                          throw new SQLException("Invoice ID is null.");
                      }

                      writeLog(pageContext,"Deleting Invoice ID --> " + invIdFordele, 4);

                      // Deleting the invoice lines that have same Invoice ID from header

                      deleteLinePS.setString(1, invIdFordele); //we still inside for loop/ we setting inv line ID for delete PS
                      int deletedLines = deleteLinePS.executeUpdate(); // changing into integer and passing to DB For getting Inv line iD that we need
                      writeLog(pageContext,"Deleted Line Count --> " + deletedLines, 4);

                      // Deleting invoice header of inv ID

                      deleteHeaderPS.setString(1, invIdFordele);
                      int deletedHeaders = deleteHeaderPS.executeUpdate();
                      writeLog(pageContext,"Deleted Header Count --> " + deletedHeaders, 4);
                  }
                  invAM.getOADBTransaction().commit();
                  writeLog(pageContext,"Multiple Invoice Deletion Committed", 4);
              }
              catch (SQLException e)
              {
                  invAM.getOADBTransaction().rollback();
                  writeLog(pageContext,"Multiple Delete Exception --> " + e, 4);
                  throw new OAException("Error occurred while deleting invoices.", OAException.ERROR);
              }
              finally
              {
                  try
                  {
                      if (deleteLinePS != null)
                      {
                          deleteLinePS.close();
                      }
                      if (deleteHeaderPS != null)
                       {
                          deleteHeaderPS.close();
                       }
                  }
                  catch (Exception e)
                  {
                      writeLog(pageContext, "Statement Close Exception --> " + e, 4);
                  }
              }

              // after delete or can't delete. we refresh both View Objects

              hVO.executeQuery();
              lVO.executeQuery();

               // Reset remaining selection flags

              RowSetIterator resetIterator = hVO.createRowSetIterator("ResetSelectFlagIterator"); //Create a separate iterator named StatusIterator.(as placing your finger at the beginning of the book)

              while (resetIterator.hasNext()) //asks if next is available. if so
              {
                  Row row = resetIterator.next(); //get the next row
                  row.setAttribute("SelectFlag", "N");
              }

              resetIterator.closeRowSetIterator();

              throw new OAException("Selected invoices deleted successfully.",OAException.CONFIRMATION);
          }

          
          if ("view".equals(event))
          {
              writeLog(pageContext, "INSIDE VIEW EVENT", 4);
              
                        pageContext.setForwardURL ("OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/ViewPG"   ,
                                                   null                                                                   ,
                                                   OAWebBeanConstants.KEEP_MENU_CONTEXT                                   ,
                                                   null                                                                   ,
                                                   null                                                                   ,
                                                   false                                                                  ,
                                                   OAWebBeanConstants.ADD_BREAD_CRUMB_YES                                 ,
                                                   OAWebBeanConstants.IGNORE_MESSAGES
                                                  );
          }
          
          
          if("next".equals(event))
          {
              writeLog(pageContext, "Inside Create Event", 4);

              pageContext.setForwardURL
              (
                  "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/SublayoutPG",
                  null,
                  OAWebBeanConstants.KEEP_MENU_CONTEXT,  //Web Beans is an application class in Java that holds business logic and can be called directly from Java code or through Unified Expression Language (EL)
                  null,
                  null,
                  false,
                  OAWebBeanConstants.ADD_BREAD_CRUMB_YES,
                  OAWebBeanConstants.IGNORE_MESSAGES
              );
          }
          

      
      }

     private void writeLog(OAPageContext pageContext, String text, int i)
     {
         System.out.println(text);
         pageContext.writeDiagnostics(this, text, i);
     }
 
 }
