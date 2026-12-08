//PFR
               if(event.equals("delete"))
               {
                   System.out.println("inside Delete Operation");
                   try
                   {
                       String              rowRef  =   pageContext.getParameter(EVENT_SOURCE_ROW_REFERENCE);
                       InvHeaderEVORowImpl row     =   (InvHeaderEVORowImpl)invoiceAM.findRowByRef(rowRef);
                       
                       System.out.println("inside Delete Operation event Before " + row.getAttribute("InvoiceId"));
                       
                       pageContext.putSessionValue("id",row.getAttribute("InvoiceId").toString());
                       
                       System.out.println("inside Delete Operation event After " + row.getAttribute("InvoiceId"));
                       OAException descMesg = new OAException("Are you Sure Delete the Invoice?");
                       OAException instrMsg = new OAException("Press Yes to delete the Request");
                       OADialogPage dialogPage = new OADialogPage(OAException.WARNING,descMesg,instrMsg,"","");
                       dialogPage.setOkButtonToPost(true);
                       dialogPage.setNoButtonToPost(true);
                       dialogPage.setPostToCallingPage(true);
                       dialogPage.setOkButtonItemName("SaveYes");
                       dialogPage.setNoButtonItemName("SaveNo");
                       pageContext.redirectToDialogPage(dialogPage);
                   }
                   catch (Exception e) 
                   {
                       System.out.println("delete Exc --> " + e);
        
                   }  
               
               }
//PR
//PR
         if(event.equals("delete")) 
         {
             System.out.println("Inside PR Delete");
             
             String  invoiceId       =   null    ;
             
             try 
             {
                 invoiceId    = pageContext.getSessionValue("id").toString();
             }
             catch(Exception e)
             {
                 System.out.println("Inside PR Delete Exception : " + e);
             }
             
             if(invoiceId!=null && invoiceId !="") 
             {
                 if(pageContext.getParameter("SaveYes")!=null) 
                 {
                     invHeaderEVO.setWhereClause("INVOICE_ID=" +invoiceId);
                     invHeaderEVO.executeQuery();
                     invHeaderEVO.first();
//                     System.out.println("Update Row Printed");
                     Row headerRow   =   invHeaderEVO.getCurrentRow();
                     headerRow.remove();
                     
                     System.out.println(headerRow);
                     
                     invoiceAM.getOADBTransaction().commit(); // Only header EVO row
                    
                 }
             }
             
         }
