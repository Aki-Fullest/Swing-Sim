All coordinates passed to a Graphics2D object are specified in a device-independent coordinate system called User Space, 
which is used by applications. The Graphics2D object contains an AffineTransform object as part of 
its rendering state that defines how to convert coordinates from user space to device-dependent coordinates in Device Space.

Coordinates in device space usually refer to individual device pixels and are aligned on the infinitely thin gaps between these pixels.
Some Graphics2D objects can be used to capture rendering operations for storage into a graphics metafile 
for playback on a concrete device of unknown physical resolution at a later time. 
Since the resolution might not be known when the rendering operations are captured, the Graphics2D Transform is set up to transform user coordinates 
to a virtual device space that approximates the expected resolution of the target device. 
Further transformations might need to be applied at playback time if the estimate is incorrect.

Some of the operations performed by the rendering attribute objects occur in the device space, but all Graphics2D methods take user space coordinates.

Every Graphics2D object is associated with a target that defines where rendering takes place.
A GraphicsConfiguration object defines the characteristics of the rendering target, such as pixel format and resolution. 
The same rendering target is used throughout the life of a Graphics2D object.

When creating a Graphics2D object, the GraphicsConfiguration specifies the default transform for the target of the Graphics2D (a Component or Image). 
This default transform maps the user space coordinate system to screen and printer device coordinates such that the origin maps to the upper 
left hand corner of the target region of the device with increasing X coordinates extending to the right and increasing Y coordinates extending downward. 
The scaling of the default transform is set to identity for those devices that are close to 72 dpi, such as screen devices. 
The scaling of the default transform is set to approximately 72 user space coordinates per square inch for high resolution devices, such as printers. 
For image buffers, the default transform is the Identity transform. 
