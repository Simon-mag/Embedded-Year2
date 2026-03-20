
library IEEE;
use IEEE.STD_LOGIC_1164.ALL;
use IEEE.NUMERIC_STD.ALL;


entity tenta_rtl_20180218 is
    Port (
        clk         : in  std_logic;
        reset_n     : in  std_logic;
        in_a        : in  std_logic_vector(5 downto 0);
        in_b        : in  std_logic_vector(5 downto 0);
        in_c        : in  std_logic_vector(6 downto 0);
        
        out_x       : out std_logic;
        out_y       : out std_logic);
        
end tenta_rtl_20180218;

architecture rtl of tenta_rtl_20180218 is
    signal in_c_r      : std_logic_vector(6 downto 0);
    signal in_a_plus_b : std_logic_vector(6 downto 0);
begin
    
    p_main : process(clk, reset_n)
    variable equal : std_logic;
    begin
        if rising_edge(clk) then
            in_c_r <= in_c;
            in_a_plus_b <= std_logic_vector(unsigned("0" & in_a) + unsigned("0" & in_b));
            
        
            if in_a_plus_b = in_c_r then
                equal := '1';
            else
                equal := '0';
            end if;
             if equal = '1' then
                out_y <= '0';
                out_x <= '1';
            else
            
                out_y <= '1';
                out_x <= '0';
            end if;
                
        end if;
        
        if reset_n = '0' then
            out_x <= '0';
        end if;
    end process p_main;

end rtl;
