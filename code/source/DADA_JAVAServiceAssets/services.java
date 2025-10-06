package DADA_JAVAServiceAssets;

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.nio.charset.StandardCharsets;
// --- <<IS-END-IMPORTS>> ---

public final class services

{
	// ---( internal utility methods )---

	final static services _instance = new services();

	static services _newInstance() { return new services(); }

	static services _cast(Object o) { return (services)o; }

	// ---( server methods )---




	public static final void convertByteToString (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(convertByteToString)>> ---
		// @sigtype java 3.5
		// [i] object:0:required inputBytes
		// [o] field:0:required outputString
		IDataCursor pipelineCursor = pipeline.getCursor();
		try {
		    // Get the input byte array from the pipeline
		    byte[] inputBytes = (byte[]) IDataUtil.get(pipelineCursor, "inputBytes");
		
		    if (inputBytes == null) {
		        throw new ServiceException("Input 'inputBytes' cannot be null");
		    }
		
		    // Convert bytes to string using UTF-8 encoding
		    String resultString = new String(inputBytes, StandardCharsets.UTF_8);
		
		    // Put the result back into the pipeline
		    IDataUtil.put(pipelineCursor, "outputString", resultString);
		
		} catch (Exception e) {
		    throw new ServiceException("Error converting bytes to string: " + e.getMessage());
		} finally {
		    pipelineCursor.destroy();
		}
		// --- <<IS-END>> ---

                
	}



	public static final void getPackageCount (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getPackageCount)>> ---
		// @sigtype java 3.5
		IDataCursor pipelineCursor = pipeline.getCursor();
		try {
		    // --- Call the built-in service: wm.server.packages:packageList ---
		    IData result = Service.doInvoke("wm.server.packages", "packageList", null);
		
		    if (result != null) {
		        // Get the packages document list
		        IDataCursor resultCursor = result.getCursor();
		        IData[] packages = IDataUtil.getIDataArray(resultCursor, "packages");
		        resultCursor.destroy();
		
		        int packageCount = 0;
		        if (packages != null) {
		            packageCount = packages.length;
		        }
		
		        // Put the result back into pipeline
		        IDataUtil.put(pipelineCursor, "packageCount", String.valueOf(packageCount));
		    } else {
		        IDataUtil.put(pipelineCursor, "packageCount", "0");
		    }
		
		} catch (Exception e) {
		    throw new ServiceException("Error while getting package list: " + e.getMessage());
		} finally {
		    pipelineCursor.destroy();
		}
		// --- <<IS-END>> ---

                
	}



	public static final void javaService (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(javaService)>> ---
		// @sigtype java 3.5
		// --- <<IS-START>> ---
		// Get the pipeline cursor
		IDataCursor pipelineCursor = pipeline.getCursor();
		
		// Get input string from pipeline
		IData personDoc = IDataUtil.getIData(pipelineCursor, "Person");
		 String inputName=null;
		 String inputAge=null;
		 String inputAddress=null;
		if (personDoc != null) {
		    // Create a cursor for the Person document
		    IDataCursor personCursor = personDoc.getCursor();
		
		    // Read fields inside the Person document
		     inputName = IDataUtil.getString(personCursor, "Name");
		     inputAge = IDataUtil.getString(personCursor, "Age");
		     inputAddress = IDataUtil.getString(personCursor, "Address");
		
		    // Always destroy the inner cursor
		    personCursor.destroy();
		
		    // (You can use these values for processing now)
		}
		
		pipelineCursor.destroy();
		
		
		
		// Initialize output variable
		String OutputString = "You need to provide data for all input fields";
		
		if (inputName != null &&inputAge != null &&inputAddress != null) {
		    // Calculate number of characters
			IDataUtil.put(pipelineCursor, "OutputString", inputName +" is of age "+inputAge+" And from "+inputAddress);
			
		}
		
		// Put result back into pipeline
		IDataUtil.put(pipelineCursor, "OutputString", String.valueOf(OutputString));
		
		// Destroy cursor
		pipelineCursor.destroy();
		// --- <<IS-END>> ---

                
	}
}

