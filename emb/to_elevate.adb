package body Elevator is

   procedure Request_Floor (E : in out Elevator_State; Target : Floor_Number) is
   begin
      -- Runtime check: Target is already constrained to 1..10 by subtype,
      -- but we also guard against moving while doors are open.
      if E.Door_Open then
         Put_Line ("[ERROR] Cannot move while door is open.");
         raise Invalid_Floor;
      end if;

      if Target > E.Current_Floor then
         E.Moving := Up;
      elsif Target < E.Current_Floor then
         E.Moving := Down;
      else
         E.Moving := Idle;
      end if;

      Put_Line ("Moving " & Direction'Image (E.Moving) &
                " from floor " & Floor_Number'Image (E.Current_Floor) &
                " to " & Floor_Number'Image (Target));

      E.Current_Floor := Target;
      E.Moving := Idle;
   end Request_Floor;

   procedure Load_Passenger (E : in out Elevator_State; Weight : Weight_Kg) is
   begin
      -- Explicit contract: reject if overloaded
      if E.Load + Weight > Weight_Kg'Last then
         raise Overweight_Error;
      end if;
      E.Load := E.Load + Weight;
      Put_Line ("Loaded " & Weight_Kg'Image (Weight) & " kg. Total: " &
                Weight_Kg'Image (E.Load) & " kg.");
   end Load_Passenger;

   procedure Unload_All (E : in out Elevator_State) is
   begin
      E.Load := 0;
      E.Door_Open := True;
      Put_Line ("Doors open. All passengers unloaded.");
   end Unload_All;

   function Status (E : Elevator_State) return String is
   begin
      return "Floor=" & Floor_Number'Image (E.Current_Floor) &
             " Load=" & Weight_Kg'Image (E.Load) & "kg" &
             " Door=" & Boolean'Image (E.Door_Open);
   end Status;

end Elevator;
