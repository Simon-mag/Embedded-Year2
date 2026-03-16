
library IEEE;
use IEEE.STD_LOGIC_1164.ALL;

use IEEE.NUMERIC_STD.ALL;


entity Task_1 is
    Port ( 
    clk              : in  std_logic;
    reset_n          : in  std_logic;
    
    async_in         : in  std_logic;
    in_a             : in  std_logic;
    in_b             : in  std_logic;
    in_c             : in  std_logic;
    
    compare_data     : in  std_logic_vector(7 downto 0);
    input_data       : in  std_logic_vector(7 downto 0);
    input_data_valid : in  std_logic;
    
    async_out_n      : out std_logic;
    logic_active     : out std_logic;
    compare_equal    : out std_logic
    
    );
end Task_1;

architecture rtl of Task_1 is
    
signal in_b_r            : std_logic;
signal in_a_r            : std_logic;
signal ab_res            : std_logic;

begin

async_out_n  <= not async_in;
logic_active <= ab_res when in_c = '1' else '0'; 


p_main : process(clk, reset_n)
variable equal : std_logic;
begin
    if rising_edge(clk) then
    
        if input_data_valid = '1' then
            if (unsigned(compare_data) = unsigned(input_data)) then
                equal := '1';
            else 
                equal := '0';
            end if;
            
            compare_equal <= equal;
        end if;
        
        ab_res <= in_b_r and in_a_r;    
    end if;
    
    
    if reset_n = '0' then
        compare_equal <= '0';
    end if;
    
end process p_main;



p_sync : process(clk)
begin
    if rising_edge(clk) then
        in_b_r <= in_b;
        
        in_a_r <= in_a;
    end if;
end process p_sync;

end rtl;
