
library IEEE;
use IEEE.STD_LOGIC_1164.ALL;
use IEEE.NUMERIC_STD.ALL;


entity Tenta_rtl_20230530 is
  Port ( 
    clk     : in  std_logic;
    reset_n : in  std_logic;
    
    button  : in  std_logic;
    data_a  : in  std_logic_vector(15 downto 0);
    data_b  : in  std_logic_vector(15 downto 0);
    
    equal       : out std_logic;
    equal_led   : out std_logic
  );
end Tenta_rtl_20230530;

architecture rtl of Tenta_rtl_20230530 is
    signal equal_int : std_logic;
    signal button_r  : std_logic;
    signal button_2r : std_logic;
begin
    
    p_main : process(clk)
    begin
        if rising_edge(clk) then
            button_r  <= button;
            button_2r <= button_r;
            
            if data_b = data_a then
                equal_int <= '1';
            else 
                equal_int <= '0';
            end if;
            
            equal     <=  equal_int;
            equal_led <= (button_2r and equal_int); 
            
        end if;
        if reset_n = '0' then
            equal_led <= '0';
            equal_int <= '0';
        end if;
        
    end process p_main;

end architecture rtl;
