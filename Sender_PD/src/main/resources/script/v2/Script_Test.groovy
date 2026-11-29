
import org.quartz.*
import org.quartz.impl.StdSchedulerFactory

// 1. Define a simple Job class that implements org.quartz.Job
public class HelloJob implements Job {
    void execute(JobExecutionContext context) throws JobExecutionException {
        println "Job executed at: ${new Date()} - Hello from Quartz Scheduler!"
    }
}

try {
    // 2. Obtain a Scheduler instance from the Factory
    Scheduler scheduler = StdSchedulerFactory.getDefaultScheduler()
    scheduler.start()

    // 3. Define the Job and tie it to our HelloJob class
    JobDetail job = JobBuilder.newJob(HelloJob.class)
        .withIdentity("myJob", "group1")
        .build()

    // 4. Trigger the job to run now, and then repeat every 5 seconds
    Trigger trigger = TriggerBuilder.newTrigger()
        .withIdentity("myTrigger", "group1")
        .startNow()
        .withSchedule(SimpleScheduleBuilder.simpleSchedule()
            .withIntervalInSeconds(5)
            .repeatForever())
        .build()

    // 5. Schedule the job using the trigger
    scheduler.scheduleJob(job, trigger)
    println "Job has been scheduled successfully. Running..."

    // Let the main script run for 16 seconds to let the job fire a few times
    Thread.sleep(16000)

    // 6. Shutdown the scheduler gracefully
    scheduler.shutdown(true)
    println "Scheduler shut down."

} catch (SchedulerException se) {
    se.printStackTrace()
}