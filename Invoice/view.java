/*===========================================================================+
 |   Copyright (c) 2001, 2005 Oracle Corporation, Redwood Shores, CA, USA    |
 |                         All rights reserved.                              |
 +===========================================================================+
 |  HISTORY                                                                  |
 +===========================================================================*/
package xxitscust.oracle.apps.xxitscust.invoice.webui;

import oracle.apps.fnd.common.VersionInfo;
import oracle.apps.fnd.framework.OAViewObject;
import oracle.apps.fnd.framework.webui.OAControllerImpl;
import oracle.apps.fnd.framework.webui.OAPageContext;
import oracle.apps.fnd.framework.webui.OAWebBeanConstants;
import oracle.apps.fnd.framework.webui.beans.OAWebBean;
import oracle.apps.po.common.webui.ClientUtil;

import xxitscust.oracle.apps.xxitscust.invoice.server.InvoiceAMImpl;

/**
 * Controller for ...
 */
public class ViewCO extends OAControllerImpl
{
  public static final String RCS_ID="$Header$";
  public static final boolean RCS_ID_RECORDED =
        VersionInfo.recordClassVersion(RCS_ID, "%packagename%");

  /**
   * Layout and page setup logic for a region.
   * @param pageContext the current OA page context
   * @param webBean the web bean corresponding to the region
   */
   
   ClientUtil cu = new ClientUtil();
  public void processRequest(OAPageContext pageContext, OAWebBean webBean)
  {
    super.processRequest(pageContext, webBean);
    
      InvoiceAMImpl invAM = (InvoiceAMImpl)pageContext.getApplicationModule(webBean); 
      OAViewObject hVO = invAM.getHeaderVO();
      OAViewObject lVO = invAM.getLineVO();
    
      cu.setViewOnlyRecursive(pageContext, webBean);
      
      String event = null;
      
      try 
      {
          event = pageContext.getParameter(EVENT_PARAM);
      }
      catch (Exception e) 
      {
          writeLog(pageContext,"Can't get the event" + e, 4);
      }
      
      if(event.equals("view"))
        {
            String  invoiceID       =   null      ,
                    whereClause     =   "1=1"     ;
                    
            invoiceID = pageContext.getParameter("p_inoive_id");
            writeLog(pageContext,"Inv ID ---> " + invoiceID,4);
            
            whereClause = whereClause + " and invoice_id = " +  invoiceID;
            writeLog(pageContext,"whereClause ---> " + whereClause,4);
            

            hVO.setWhereClause(whereClause);         //headerVO
            hVO.executeQuery();
            hVO.first();
            lVO.setWhereClause(whereClause);         //lineVO
            lVO.executeQuery();
            lVO.first();
            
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
    
    
    
      String event = null;
      
      try 
      {
          event = pageContext.getParameter(EVENT_PARAM);
      }
      catch (Exception e) 
      {
          writeLog(pageContext,"Can't get the event" + e, 4);
      }
      
      if ("back".equals(event))
      {
          writeLog(pageContext, "INSIDE VIEW EVENT", 4);
          
                    pageContext.setForwardURL ("OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/SearchPG"   ,
                                               null                                                                   ,
                                               OAWebBeanConstants.KEEP_MENU_CONTEXT                                   ,
                                               null                                                                   ,
                                               null                                                                   ,
                                               false                                                                  ,
                                               OAWebBeanConstants.ADD_BREAD_CRUMB_YES                                 ,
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
