

# BatchLookupResponseDataModrinthValue

## anyOf schemas
* [AmbiguousLookup](AmbiguousLookup.md)
* [ProjectSummary](ProjectSummary.md)

NOTE: this class is nullable.

## Example
```java
// Import classes:
import com.strubium.moddex.model.BatchLookupResponseDataModrinthValue;
import com.strubium.moddex.model.AmbiguousLookup;
import com.strubium.moddex.model.ProjectSummary;

public class Example {
    public static void main(String[] args) {
        BatchLookupResponseDataModrinthValue exampleBatchLookupResponseDataModrinthValue = new BatchLookupResponseDataModrinthValue();

        // create a new AmbiguousLookup
        AmbiguousLookup exampleAmbiguousLookup = new AmbiguousLookup();
        // set BatchLookupResponseDataModrinthValue to AmbiguousLookup
        exampleBatchLookupResponseDataModrinthValue.setActualInstance(exampleAmbiguousLookup);
        // to get back the AmbiguousLookup set earlier
        AmbiguousLookup testAmbiguousLookup = (AmbiguousLookup) exampleBatchLookupResponseDataModrinthValue.getActualInstance();

        // create a new ProjectSummary
        ProjectSummary exampleProjectSummary = new ProjectSummary();
        // set BatchLookupResponseDataModrinthValue to ProjectSummary
        exampleBatchLookupResponseDataModrinthValue.setActualInstance(exampleProjectSummary);
        // to get back the ProjectSummary set earlier
        ProjectSummary testProjectSummary = (ProjectSummary) exampleBatchLookupResponseDataModrinthValue.getActualInstance();
    }
}
```


