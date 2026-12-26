package commands;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Optional;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationanywhere.botcommand.commands.GetCurrentUtcDateTimeCommand;
import com.automationanywhere.botcommand.data.Value;

/**
 * Runs the class that the SDK generates from GetCurrentUtcDateTime. A bot loads
 * this class, and it needs the runtime SDK, which the action itself does not.
 */
public class Test_GetCurrentUtcDateTimeCommand {

    @Test
    public void testExecute_ReturnsUtcDateTime() {
        Optional<Value> result = new GetCurrentUtcDateTimeCommand()
            .execute(null, new HashMap<>(), new HashMap<>());

        Assert.assertTrue(result.isPresent(), "The command should return a value");

        ZonedDateTime dateTime = (ZonedDateTime) result.get().get();
        Assert.assertEquals(
            dateTime.getOffset(),
            ZoneOffset.UTC,
            "Timezone should be UTC"
        );
    }

}
