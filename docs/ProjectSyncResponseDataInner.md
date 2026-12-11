

# ProjectSyncResponseDataInner

## anyOf schemas
* [ProjectIndex](ProjectIndex.md)
* [ProjectTombstone](ProjectTombstone.md)

## Example
```java
// Import classes:
import com.strubium.moddex.model.ProjectSyncResponseDataInner;
import com.strubium.moddex.model.ProjectIndex;
import com.strubium.moddex.model.ProjectTombstone;

public class Example {
    public static void main(String[] args) {
        ProjectSyncResponseDataInner exampleProjectSyncResponseDataInner = new ProjectSyncResponseDataInner();

        // create a new ProjectIndex
        ProjectIndex exampleProjectIndex = new ProjectIndex();
        // set ProjectSyncResponseDataInner to ProjectIndex
        exampleProjectSyncResponseDataInner.setActualInstance(exampleProjectIndex);
        // to get back the ProjectIndex set earlier
        ProjectIndex testProjectIndex = (ProjectIndex) exampleProjectSyncResponseDataInner.getActualInstance();

        // create a new ProjectTombstone
        ProjectTombstone exampleProjectTombstone = new ProjectTombstone();
        // set ProjectSyncResponseDataInner to ProjectTombstone
        exampleProjectSyncResponseDataInner.setActualInstance(exampleProjectTombstone);
        // to get back the ProjectTombstone set earlier
        ProjectTombstone testProjectTombstone = (ProjectTombstone) exampleProjectSyncResponseDataInner.getActualInstance();
    }
}
```


