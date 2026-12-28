package groceryApplication_Retry;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class groceryApp_Retry implements IRetryAnalyzer
{
	//Logger and LogManager are two predefined classes used for retry mechanism.
	private static final Logger LOG = (Logger) LogManager.getLogger("Retry.class");
	private static final int maxTry = 2;//maxTry indicates number of retry counts.
	private int count = 0;

	@Override
	public boolean retry(final ITestResult iTestResult) //retry is a predefined method in IRetryAnalyzer interface
	{
	if (!iTestResult.isSuccess())
	{
	if (this.count < maxTry) //if count <maxtry it means it got skipped once.
	{
	LOG.info("Retrying test " + iTestResult.getName() + " with status "
	+ getResultStatusName(iTestResult.getStatus()) + " for the " + (this.count + 1) + " time(s).");
	this.count++;
	return true;
	}
	}
	return false;
	}

	public String getResultStatusName(final int status) {
	String resultName = null;
	if (status == 1) {
	resultName = "SUCCESS";
	}
	if (status == 2) {
	resultName = "FAILURE";
	}
	if (status == 3) {
	resultName = "SKIP";
	}
	return resultName;
	}
}
