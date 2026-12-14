with Ada.Text_IO; use Ada.Text_IO;
with Elevator;    use Elevator;

procedure Main is

   E : Elevator_State;

   task Safety_Monitor;

   task body Safety_Monitor is
   begin
      loop
         delay 1.0;
         if E.Load > 800 then
            Put_Line ("[WARN] Load above 800 kg: " & Weight_Kg'Image (E.Load));
         end if;
      end loop;
   end Safety_Monitor;

begin
   Put_Line ("=== Elevator Controller (Ada) ===");
   Put_Line ("Initial: " & Status (E));

   -- Normal operation
   Request_Floor (E, 5);
   Load_Passenger (E, 300);
   Load_Passenger (E, 250);
   Request_Floor (E, 8);
   Unload_All (E);

   -- Demonstrate Ada's runtime range check:
   -- Requesting floor 11 would raise Constraint_Error automatically.
   begin
      Request_Floor (E, 11);
   exception
      when Constraint_Error =>
         Put_Line ("[CAUGHT] Floor 11 is out of range (1..10).");
   end;

   -- Demonstrate explicit exception contract
   begin
      Load_Passenger (E, 900);
   exception
      when Overweight_Error =>
         Put_Line ("[CAUGHT] Overweight_Error: passenger rejected.");
   end;

   Put_Line ("Final: " & Status (E));
end Main;
