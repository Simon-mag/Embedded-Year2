
library IeEE;
use IEEE.STD_LOGIC_1164.ALL;
use IEEE.NUMERIC_STD.ALL;


entity tenta_rtl_20160313 is
    Port ( 
        clk         : in  std_logic;
        reset_n     : in  std_logic;
        
        in_a        : in  std_logic;
        input_y     : in  std_logic_vector(3 downto 0);
        input_x     : in  std_logic_vector(3 downto 0);
    
        out_b       : out std_logic;
        output1     : out std_logic;
        output2     : out std_logic;
        output3     : out std_logic);
end tenta_rtl_20160313;

architecture rtl of tenta_rtl_20160313 is
    signal input_y_r    : std_logic_vector(3 downto 0);
begin

    out_b <= not in_a;
    
    p_main : process(clk, reset_n)
    variable equal : std_logic;
    variable x_less_than_y : std_logic;
    begin
        if rising_edge(clk) then
            
            if input_y_r = input_x then
                equal := '1';
            else 
                equal := '0';
            end if;    
            if input_x < input_y_r then
                x_less_than_y := '1';
            else 
                x_less_than_y := '0';
            end if;
            
            if equal = '1' then
                output3 <= '0';
                output1 <= '0';
            else 
                output3 <= x_less_than_y;
                output1 <= not x_less_than_y;
            end if;  
              
            
            output2 <= equal;

--            if input_y_r = input_x then
--                output1 <= '0';
--                output2 <= '1';
--                output3 <= '0';
--            elsif input_x < input_y_r then
--                output1 <= '0';
--                output2 <= '0';
--                output3 <= '1';
--            else 
--                output1 <= '1';
--                output2 <= '0';
--                output3 <= '0';
--            end if;
            
            input_y_r   <= input_y;
        end if;
       
        if reset_n = '0' then
            output1 <= '0';
            output2 <= '0';
            output3 <= '0';
        end if;
    end process p_main;

end rtl;
