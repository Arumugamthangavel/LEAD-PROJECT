 /*===========================================================================+
  |   Copyright (c) 2001, 2005 Oracle Corporation, Redwood Shores, CA, USA    |
  |                         All rights reserved.                              |
  +===========================================================================+
  |  HISTORY                                                                  |
  +===========================================================================*/
 package xxitscust.oracle.apps.xxitscust.invoice.webui;

 import java.io.PrintWriter;
 import java.io.StringWriter;

 import java.sql.CallableStatement;
 import java.sql.SQLException;
 import java.sql.Types;

 import oracle.apps.fnd.common.VersionInfo;
 import oracle.apps.fnd.framework.OAException;
 import oracle.apps.fnd.framework.OARow;
 import oracle.apps.fnd.framework.OAViewObject;
 import oracle.apps.fnd.framework.server.OADBTransaction;
 import oracle.apps.fnd.framework.webui.OAControllerImpl;
 import oracle.apps.fnd.framework.webui.OADialogPage;
 import oracle.apps.fnd.framework.webui.OAPageContext;
 import oracle.apps.fnd.framework.webui.OAWebBeanConstants;
 import oracle.apps.fnd.framework.webui.beans.OAWebBean;

 import oracle.jbo.Row;

 import oracle.jbo.RowSetIterator;

 import xxitscust.oracle.apps.xxitscust.invoice.server.InvoiceAMImpl;
import xxitscust.oracle.apps.xxitscust.invoice.server.LineEVORowImpl;


/**
 * Controller for ...
 */
 public class CreateCO extends OAControllerImpl
 {
   public static final String RCS_ID="$Header$";
   public static final boolean RCS_ID_RECORDED =
         VersionInfo.recordClassVersion(RCS_ID, "%packagename%");

   /**
    * Layout and page setup logic for a region.
    * @param pageContext the current OA page context
    * @param webBean the web bean corresponding to the region
    */
    public void processRequest(OAPageContext pageContext, OAWebBean webBean)
    {
        
        super.processRequest(pageContext, webBean);

        writeLog(pageContext, "Inside PR of Create CO", 4);
//-----------------------------------------------------------------------------------------------------------------------------
        InvoiceAMImpl invAM =    (InvoiceAMImpl)pageContext.getApplicationModule(webBean);
        OAViewObject cvo = invAM.getHeaderEVO();
        OAViewObject lvo = invAM.getLineEVO();
        writeLog(pageContext, "Invoice EVO Retrieved", 4);
//-------------------------------------------------------------------------------------------------------------------------------

         String event = null, invId = null; 
         try 
         {
             event = pageContext.getParameter(EVENT_PARAM);
         }
         catch (Exception e) 
         {
             writeLog(pageContext,"Can't get the event" + e, 4);
         }
            writeLog(pageContext,"Event is......." + event, 4);


//====================================================================================            
        try 
           {
               invId =   pageContext.getSessionValue("id").toString();
               System.out.println("Dialog box getting "+invId);
           }
           catch (Exception e) 
           {
             System.out.println("Exception In Session Value -->" + e);
           } 

                   if(invId != null && invId !="")
                       {
                           if(pageContext.getParameter("SaveYes")!=null)
                           {
                
                           System.out.println("Inside Save Yes");
                             lvo.setWhereClause("invoice_id = '"+invId+"'");
                             lvo.executeQuery();
                             lvo.first();

                             Row row   =   lvo.getCurrentRow();

                             row.remove();
                             invAM.getOADBTransaction().commit();

                               String  whereClause =   "1=1";
                               whereClause =   whereClause +"  and invoice_id  =   "+invId;
                               System.out.println("Where Clause    =>  "+whereClause);
                               lvo.setWhereClause(whereClause);
                               lvo.executeQuery();
                               lvo.first();

                               System.out.println("This is LineEVO Query --> "                   + lvo.getQuery()          );
                               System.out.println("This is LineEVO  Row Count --> "           + lvo.getRowCount()       );
                               System.out.println("invLineEVO Get Fetched Row Count --> "   + lvo.getFetchedRowCount());
                             throw new OAException( " Invoice ID NO. "+ invId + " has been Deleted successfully!" , OAException.CONFIRMATION);
                           }
                       }
   
//============================================================================          
             // creation event continuation od Search page HEADER


             if("create".equals(event))
             {
                try
                {
                    if(!cvo.isPreparedForExecution())
                    {
                        writeLog(pageContext, "Preparing Invoice EVO", 4);
         
                        cvo.setMaxFetchSize(0);
                        cvo.executeQuery();
                    }
         
                    writeLog(pageContext, "Invoice EVO Prepared", 4);
         
                    OARow nrow = (OARow)cvo.createRow();
                    writeLog(pageContext, "Invoice Row Created", 4);
         
                    cvo.insertRow(nrow);
                    nrow.setNewRowState(nrow.STATUS_INITIALIZED);
                    writeLog(pageContext, "Invoice Row Inserted Successfully", 4);
                    
                    
                    String Invoiceid = null;
                    
                    try 
                    {
                        Invoiceid = invAM.getOADBTransaction().getSequenceValue("xxits_ims_inv_header_t_s").toString();
                        writeLog(pageContext,"Invoice sequence Gotten "+ Invoiceid, 4);
                    }
                    catch (Exception e) 
                    {
                        writeLog(pageContext,"Invoice sequence gotten error"+ e, 4);
                    }
                    
                    writeLog(pageContext,"trying to set it for InvoiceId(Clolumn name) ", 4);
                    
                    nrow.setAttribute("InvoiceId", Invoiceid);
                    
                    writeLog(pageContext,"Invoice ID ---->  " + Invoiceid, 4);
                    
                    try 
                    {
                        String invoiceNumber = null;
                        
//                        invoiceNumber = String.format("ITS-INV-%03d",Integer.parseInt(Invoiceid));
//                        nrow.setAttribute("InvoiceNumber", invoiceNumber);

                        nrow.setAttribute("InvoiceNumber","ITS-INV-00"+Invoiceid);                        
                        writeLog(pageContext,"Invoice ID ---->  " + invoiceNumber, 4);
                    }
                    catch (Exception e) 
                    {
                        e.printStackTrace();
                        StringWriter sw = new StringWriter();
                        PrintWriter pw = new PrintWriter(sw);
                    }
               
                }
                catch(Exception e)
                {
                    writeLog(pageContext, "Failed to Insert Invoice Data --> " + e, 4);
                    throw new OAException("Failed to Insert Invoice Data: " + e.getMessage(), OAException.ERROR);
                }

             }
             
             
             // creation event continuation of Search page LINE
             // Create button for Line Table
             
              if("linecreate".equals(event))
              {
                 try
                 {
                     if(!lvo.isPreparedForExecution())
                     {
                         writeLog(pageContext, "Preparing line EVO", 4);
              
                         lvo.setMaxFetchSize(0);
                         lvo.executeQuery();
                     }
              
                     writeLog(pageContext, "Line EVO Prepared", 4);
              
                     OARow nrow = (OARow)lvo.createRow();
                     writeLog(pageContext, "line Row Created", 4);
              
                     lvo.insertRow(nrow);
                     nrow.setNewRowState(nrow.STATUS_INITIALIZED);
                     writeLog(pageContext, "line Row Inserted Successfully", 4);
                     
                     
                     String InvoiceLineid = null;
                     
   //                  InvoiceLineid = invAM.getOADBTransaction().getSequenceValue("xxits_ims_inv_line_t_s").toString();
    //                 nrow.setAttribute("InvoiceLineId", InvoiceLineid);
                     
                     System.out.print("InvoiceLine ID ---->" + InvoiceLineid);
                     
                 }
                 catch(Exception e)
                 {
                     writeLog(pageContext, "Failed to Insert Invoice Data --> " + e, 4);
                     throw new OAException("Failed to Insert Invoice Data: " + e.getMessage(), OAException.ERROR);
                 }
                 
              }
             
             
             
             // update continuation of search page
             
             if("update".equals(event))
             {
             
                 writeLog(pageContext, "Inside Update event", 4);
                 String  invoicenum  = null  ,
                         whereClause = "1=1" ;
                         
                 invoicenum = pageContext.getParameter("p_inoive_num");
                 
                 
                 writeLog(pageContext, "Invoice number ---> " + invoicenum, 4);
                 
                 whereClause = whereClause + " and invoice_id = " + invoicenum ;
                 
                 writeLog(pageContext, "invoicenum --> " + invoicenum ,4);
                 
                 cvo.setWhereClause(whereClause);
                            writeLog(pageContext, "where class set up done " + invoicenum ,4);
                 cvo.executeQuery();
                            writeLog(pageContext, "querry execution done " + invoicenum ,4);
                 cvo.first();  // poniting this row for delete event
                            writeLog(pageContext, "point first row" ,4);
                
                 lvo.setWhereClause(whereClause);
                            writeLog(pageContext, "where class set up done " + invoicenum ,4);
                 lvo.executeQuery();
                            writeLog(pageContext, "querry execution done " + invoicenum ,4);
                 lvo.first();  // poniting this row for delete event
                            writeLog(pageContext, "point first row" ,4);
             }
             
             
        if("lnupdate".equals(event))
        {
        
            writeLog(pageContext, "Inside Update event", 4);
            String  invoicLineNum  = null  ,
                    whereClause = "1=1" ;
                    
            
            invoicLineNum = pageContext.getParameter("p_inoive_line_num");
            whereClause = whereClause + " and invoice_line_id = " + invoicLineNum ;
           
            lvo.setWhereClause(whereClause);
                       writeLog(pageContext, "where class set up done" + invoicLineNum ,4);
            lvo.executeQuery();
                       writeLog(pageContext, "querry execution done" + invoicLineNum ,4);
            lvo.first();  // poniting this row for delete event
                       writeLog(pageContext, "point first row" ,4);
        }
             
           
           
           // Delete continuation of Header and line search page
         
              if("delete".equals(event))
              {
              
                  writeLog(pageContext, "Inside header delete event", 4);
                  String  invoicenum  = null  ,
                          whereClause = "1=1" ;
                          
                  invoicenum = pageContext.getParameter("p_inoive_num"); //inv ID(Understand Aru)
                  
                  writeLog(pageContext, "Invoice number ---> " + invoicenum, 4);
                  
                  whereClause = whereClause + " and invoice_id = " + invoicenum ;
                  
                  writeLog(pageContext, "invoicenum to check if it is ppassed the whereClause --> " + invoicenum ,4);
                  
                  cvo.setWhereClause(whereClause);
                  cvo.executeQuery();
                  //cvo.first();  
              }
          
          //In Progress
               if("lndelete".equals(event))
               {
               
                   writeLog(pageContext, "Inside Line delete event from create PG", 4);
                   String  invoicelinenum  = null  ,
                           whereClause = "1=1" ;
                           
                   invoicelinenum = pageContext.getParameter("p_inoive_line_num");
                   
                   writeLog(pageContext, "Invoice Line number ---> " + invoicelinenum, 4);
                   
                   whereClause = whereClause + " and invoice_line_id = " + invoicelinenum ; //InvoiceLineId
                   
                   writeLog(pageContext, "Invoice Line num passed whereClause--> " + whereClause ,4);
                   
                   lvo.setWhereClause(whereClause);
                   lvo.executeQuery();
                   
                   writeLog(pageContext, "Invoice Line Data deleted SuccessFully ",4);
                   
                   //cvo.first();  
               }
               
               
     
    
    }
    

   /**
    * Procedure to handle form submissions for form elements in
    * a region.
    * @param pageContext the current OA page context
    * @param webBean the web bean corresponding to the region
    */
   public void processFormRequest(OAPageContext pageContext, OAWebBean webBean)
   {
   
     super.processFormRequest(pageContext, webBean);
       
       writeLog(pageContext,"Inside PFR of Create CO",4);  
       
       InvoiceAMImpl invAM   = (InvoiceAMImpl)pageContext.getApplicationModule(webBean);
       
       OAViewObject hVO      = invAM.getHeaderVO();
       OAViewObject lVO      = invAM.getLineVO();
       OAViewObject cvo      = invAM.getHeaderEVO();
       OAViewObject lsVO     = invAM.getLineEVO();


         String event = pageContext.getParameter(EVENT_PARAM);

         writeLog(pageContext, "Event Name --> " + event, 4);

         // SAVE EVENT START      
        
        if("save".equals(event)) //making sure that event is 'go'
        {
            writeLog(pageContext, "INSIDE Save Event", 4);
            
            // Check whether invoice is submitted
                          String InvId = null;
                          String invoiceNum = null;
                          String vendorName = null;
                          String vendorSite = null;
                          String invoiceDate = null;
                          String invoiceAmount = null;
                          String invoiceType = null;
                          String invoiceCurrencyCode = null;
                          String statusValue = null;



                          // parameter from items
                          try 
                          {
                             InvId = pageContext.getParameter("InvoiceId").toString();                     
                          }
                          catch (Exception e) {
                            writeLog(pageContext,"Invoice id Exception" + e, 4);
                          }
                          try
                          {
                              invoiceNum = pageContext.getParameter("InvoiceNumIT");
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
                              writeLog(pageContext,"InvoicetypeIT Checking For CS validation -->" + invoiceType, 4);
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
                            statusValue = pageContext.getParameter("Status");
                          }
                          catch(Exception e)
                          {
                            writeLog(pageContext, "Status --> " + e, 4);
                          }
                          
                              writeLog(pageContext, "Status value is ---> " + statusValue, 4);
                              writeLog(pageContext, "Invoice ID is ---> " + InvId, 4);

            if(statusValue.equals("Submitted"))
            {
                throw new OAException("Your Status is Showing as 'Submitted'. It cannot be Saved.",OAException.WARNING);
            }
                          

                    CallableStatement validate = null;
        
                    try
                    {
                        validate = invAM.getDBTransaction().createCallableStatement( "BEGIN xxits_ims_inv_validation_pkg.header_validation(:1,:2,:3,:4,:5,:6); END;",1);
        
                        validate.setString(1, invoiceDate);// Set IN parameters for date, Currency and amount
                        validate.setString(2, invoiceCurrencyCode);
                        validate.setString(3, invoiceAmount);
                        validate.setString(4, InvId);
        
                        validate.registerOutParameter(5, Types.INTEGER);// Register OUT parameters code and message
                        validate.registerOutParameter(6, Types.VARCHAR);
        
                        // Execute PL/SQL procedure
                        validate.execute();
                        
                        int returnCode = 0;
                        
                        returnCode = validate.getInt(4);//This retrieve out parameters using correct positions
                        String returnMessage = validate.getString(5);
        
        
                        writeLog(pageContext,"Invoice Date Received --> [" + invoiceDate + "]", 4);

                        writeLog(pageContext,"Invoice Currency Received --> [" + invoiceCurrencyCode + "]", 4);

                        writeLog(pageContext,"Invoice Amount Received --> [" + invoiceAmount + "]", 4);
                        
                        writeLog(pageContext,"Invoice ID Received --> [" + invoiceAmount + "]", 4);
                                 
                        writeLog(pageContext,"Validation Return Code --> " + returnCode, 4);
                        writeLog(pageContext,"Validation Message --> " + returnMessage, 4);
                        
                        //Checking if PLSQLreturns the values or nt
                        //  too Stop saving if validation fails
                        if(returnCode != 1)
                        {
                            throw new OAException(returnMessage,OAException.ERROR);
                        }
        
                        writeLog(pageContext,"Header Validation Successful", 4);
        
                    }
                    catch(SQLException e)
                    {
                        writeLog(pageContext,"Header Validation SQL Error --> " + e.getMessage(), 4);
        
                        throw new OAException("Error during Header Validation: " + e.getMessage(),OAException.ERROR);
                    }
                    finally
                    {
                        try
                        {
                            if(validate != null)
                            {
                                validate.close();
                            }
                        }
                        catch(SQLException e)
                        {
                            writeLog(pageContext,"Statement Close Error --> " + e.getMessage(), 4);
                        }
                    }

                                                     
                    invAM.getOADBTransaction().commit(); //it makesure to commit the saved data
                    
                    pageContext.setForwardURL 
                    (
                    "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/SearchPG"    ,
                           null                                                             ,
                           OAWebBeanConstants.KEEP_MENU_CONTEXT                             , //which to keep and which to not
                           null                                                             ,
                           null                                                             , 
                           false                                                             , //hash function. go there and comeback,, true = value their// false = value not there
                           OAWebBeanConstants.ADD_BREAD_CRUMB_NO                            ,
                           OAWebBeanConstants.IGNORE_MESSAGES
                           
                        );
        }
         
       // SAVE EVENT END         


        
        // CANCEL START EVENT
        
        if ("cancel".equals(event))
         {
             writeLog(pageContext,"Inside Cancel Event",4);
        
             pageContext.setForwardURL 
             (
            "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/SearchPG"    ,
                    null                                                             ,
                    OAWebBeanConstants.KEEP_MENU_CONTEXT                             , 
                    null                                                             ,
                    null                                                             , 
                    false                                                             , 
                    OAWebBeanConstants.ADD_BREAD_CRUMB_NO                            ,
                    OAWebBeanConstants.IGNORE_MESSAGES
                    
             );

        }
       
       // CANCEL EVENT END
       
        
       // SUBMIT EVENT START
       
       if ("submit".equals(event))
        {
            
           writeLog(pageContext,"Inside Submit event",4);  
           
           String invoiceNum = null;
           String vendorName = null;
           String vendorSite = null;
           String invoiceDate = null;
           String invoiceAmount = null;
           String invoiceType = null;
           String invoiceCurrencyCode = null;
           String statusValue = null;



           // parameter from items

           try
           {
               invoiceNum = pageContext.getParameter("InvoiceNumIT");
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
               writeLog(pageContext,"InvoicetypeIT Checking For CS validation -->" + invoiceType, 4);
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
             statusValue = pageContext.getParameter("Status");
           }
           catch(Exception e)
           {
             writeLog(pageContext, "Status --> " + e, 4);
           }
           
               writeLog(pageContext, "Status value is ---> " + statusValue, 4);
           
           if("Saved".equals(statusValue))
           {
           throw new OAException("Your Status is Showing as 'Saved'. It cannot be Submitted.",OAException.WARNING);
           }

           invAM.getOADBTransaction().commit(); //it makesure to commit the saved data
           
           pageContext.setForwardURL 
           (
           "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/SearchPG"    ,
                  null                                                             ,
                  OAWebBeanConstants.KEEP_MENU_CONTEXT                             , //which to keep and which to not
                  null                                                             ,
                  null                                                             , 
                  false                                                             , //hash function. go there and comeback,, true = value their// false = value not there
                  OAWebBeanConstants.ADD_BREAD_CRUMB_NO                            ,
                  OAWebBeanConstants.IGNORE_MESSAGES
                  
            );
            
       }
       // SUBMIT EVENT END
       
       
        //Old Add event
        //      if("add".equals(event))
        //                  {
        //                      System.out.println("Inside Add Event");
        //
        //                      if(!lsVO.isPreparedForExecution())
        //                      {
        //                          lsVO.setMaxFetchSize(0);
        //                          lsVO.executeQuery();
        //                      }
        //
        //                      OARow newRow = (OARow)lsVO.createRow();
        //                      lsVO.insertRow(newRow);
        //                      newRow.setNewRowState(newRow.STATUS_INITIALIZED);
        //                  }

       
       //   ADD EVENT START
        if("add".equals(event)) //logically when press add, we create sequence and fetch the inv ID from header table and create line number. 3 in one button
        {
            writeLog(pageContext, "Inside Add Event", 4);
        
            if(!lsVO.isPreparedForExecution())
            {
                lsVO.setMaxFetchSize(0);
                lsVO.executeQuery();
            }
            
            lsVO.last();
            lsVO.next();
            OARow row = (OARow)lsVO.createRow();
            lsVO.insertRow(row);
            row.setNewRowState(Row.STATUS_INITIALIZED);             
            writeLog(pageContext,"Line Table is ready For Data Insertion", 4);
            
            Row invID = cvo.getCurrentRow();
            String Invoiceid = invID.getAttribute("InvoiceId").toString();
         
            String lineId = invAM.getOADBTransaction().getSequenceValue("xxits_ims_inv_line_t_s").toString();
            row.setAttribute("InvoiceLineId", lineId);
            writeLog(pageContext,"Line ID ----> ", 4);
            row.setAttribute("InvoiceId",Invoiceid);
            
            int rowCount = lsVO.getFetchedRowCount();
            row.setAttribute("LineNumber", rowCount);
        }
        //  ADD EVENT END


   
        if("delete".equals(event))
        {
            writeLog(pageContext, "Inside Delete ", 4);    
            Row invRow   = cvo.getCurrentRow();
            Row lineRow   = lsVO.getCurrentRow();
            
            lineRow.remove();
            invRow.remove();
        
            writeLog(pageContext, "invRow ---> " + invRow, 4);
            invAM.getOADBTransaction().commit();

        }
        
//       if("lndelete".equals(event))
//       {
//           writeLog(pageContext, "Inside Delete ", 4);    
//           Row lineRow   = lsVO.getCurrentRow();
//           
//           lineRow.remove();
//           writeLog(pageContext, "invRow ---> " + lineRow, 4);
//       
//           invAM.getOADBTransaction().commit();    
//           throw new OAException("DATA deleted", OAException.CONFIRMATION);
//
//       //          writeLog(pageContext, "Inside Delete event", 4);
//       //          String            rowREF  = pageContext.getParameter(OAWebBeanConstants.EVENT_SOURCE_ROW_REFERENCE);
//       //          InvoiceEVOImpl    rowAM   = (InvoiceEVOImpl)invAM.findRowByRef(rowREF);
//       //          rowAM.remove();
//       //          invAM.getOADBTransaction().commit();
//       //          writeLog(pageContext, "delete got commit", 4);\
//       }
       
//        if("linedelete".equals(event))
//        {
//            
//            Row row = lsVO.getCurrentRow();
//            if(row!=null)
//            {
//            row.remove();
//            }
//            writeLog(pageContext, "Invoice Line Data deleted SuccessFully ",4);
//            
//            //cvo.first();  
//        }
        
             
       if ("linedelete".equals(event))
       {
           String rowRef = pageContext.getParameter(EVENT_SOURCE_ROW_REFERENCE);
           LineEVORowImpl row = (LineEVORowImpl) invAM.findRowByRef(rowRef);
           pageContext.putSessionValue("id",row.getAttribute("InvoiceId").toString());

           OAException descMesg = new OAException("Are you sure you want to delete this invoice?");
           OAException instrMesg = new OAException("Press Yes to delete the invoice.");
           OADialogPage dialogPage = new OADialogPage( OAException.WARNING, descMesg, instrMesg, "", "");

           dialogPage.setOkButtonToPost(true);
           dialogPage.setNoButtonToPost(true);
           dialogPage.setPostToCallingPage(true);

           dialogPage.setOkButtonItemName("SaveYes");
           dialogPage.setNoButtonItemName("SaveNo");

           pageContext.redirectToDialogPage(dialogPage);

           return;
       }

   
   }
     

     private void writeLog(OAPageContext pageContext, String text, int i)
     {
         System.out.println(text);
         pageContext.writeDiagnostics(this, text, i);
     }
 }
